package org.bytedeco.javacpp.tools;

import java.io.File;
import java.io.IOException;
import java.io.PrintStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import org.apache.maven.artifact.Artifact;
import org.apache.maven.plugin.AbstractMojo;
import org.apache.maven.plugin.MojoExecutionException;
import org.apache.maven.plugin.descriptor.PluginDescriptor;
import org.apache.maven.plugin.logging.Log;
import org.apache.maven.plugins.annotations.LifecyclePhase;
import org.apache.maven.plugins.annotations.Mojo;
import org.apache.maven.plugins.annotations.Parameter;
import org.apache.maven.plugins.annotations.ResolutionScope;
import org.apache.maven.project.MavenProject;
import org.bytedeco.javacpp.Loader;
import org.bytedeco.javacpp.annotation.Properties;
import p133G3.C1491f;
import p195J3.C2446B;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@Mojo(defaultPhase = LifecyclePhase.NONE, name = "cache", requiresDependencyResolution = ResolutionScope.COMPILE_PLUS_RUNTIME, threadSafe = true)
public class CacheMojo extends AbstractMojo {

    @Parameter(property = "javacpp.classOrPackageName")
    String classOrPackageName = null;

    @Parameter(property = "javacpp.classOrPackageNames")
    String[] classOrPackageNames = null;

    @Parameter(defaultValue = "${plugin}", readonly = true, required = true)
    PluginDescriptor plugin;

    @Parameter(defaultValue = "${project}", readonly = true, required = true)
    MavenProject project;

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.apache.maven.plugin.MojoExecutionException */
    public void execute() throws MojoExecutionException {
        final Log log = getLog();
        Logger logger = new Logger() { // from class: org.bytedeco.javacpp.tools.CacheMojo.1
            @Override // org.bytedeco.javacpp.tools.Logger
            public void debug(String str) {
                log.debug(str);
            }

            @Override // org.bytedeco.javacpp.tools.Logger
            public void error(String str) {
                log.error(str);
            }

            @Override // org.bytedeco.javacpp.tools.Logger
            public void info(String str) {
                log.info(str);
            }

            @Override // org.bytedeco.javacpp.tools.Logger
            public void warn(String str) {
                log.warn(str);
            }
        };
        ClassFilter classFilter = new ClassFilter() { // from class: org.bytedeco.javacpp.tools.CacheMojo.2

            /* JADX INFO: renamed from: s */
            byte[] f69135s = Generator.signature(Properties.class).getBytes(StandardCharsets.UTF_8);

            @Override // org.bytedeco.javacpp.tools.ClassFilter
            public boolean keep(String str, byte[] bArr) {
                for (int i10 = 0; i10 < bArr.length; i10++) {
                    int i11 = 0;
                    while (true) {
                        int i12 = i10 + i11;
                        if (i12 >= bArr.length) {
                            return true;
                        }
                        byte[] bArr2 = this.f69135s;
                        if (i11 >= bArr2.length) {
                            return true;
                        }
                        if (bArr[i12] != bArr2[i11]) {
                            break;
                        }
                        i11++;
                    }
                }
                return false;
            }
        };
        try {
            Set artifacts = this.project.getArtifacts();
            ArrayList<Class> arrayList = new ArrayList();
            UserClassLoader userClassLoader = new UserClassLoader();
            ClassScanner classScanner = new ClassScanner(logger, arrayList, userClassLoader, classFilter);
            userClassLoader.addPaths(this.plugin.getPluginArtifact().getFile().getAbsolutePath());
            Iterator it = artifacts.iterator();
            while (it.hasNext()) {
                userClassLoader.addPaths(((Artifact) it.next()).getFile().getAbsolutePath());
            }
            String[] strArrMerge = BuildMojo.merge(this.classOrPackageNames, this.classOrPackageName);
            this.classOrPackageNames = strArrMerge;
            if (strArrMerge == null || strArrMerge.length == 0) {
                classScanner.addPackage(null, true);
            } else {
                for (String str : strArrMerge) {
                    classScanner.addClassOrPackage(str);
                }
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            for (Class cls : arrayList) {
                try {
                    Method method = cls.getMethod("cachePackage", new Class[0]);
                    logger.info("Caching " + cls);
                    File file = (File) method.invoke(cls, new Object[0]);
                    if (file != null) {
                        linkedHashSet.add(Loader.getCanonicalPath(file));
                    }
                } catch (NoSuchMethodException unused) {
                }
            }
            Class<?> cls2 = Class.forName("org.bytedeco.javacpp.Loader", true, userClassLoader);
            String[] strArr = (String[]) cls2.getMethod("load", Class[].class).invoke(cls2, arrayList.toArray(new Class[arrayList.size()]));
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            for (String str2 : strArr) {
                if (str2 != null) {
                    linkedHashSet2.add(new File(str2).getParent());
                }
            }
            PrintStream printStream = System.out;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("PATH=");
            String str3 = File.pathSeparator;
            sb2.append(join(str3, linkedHashSet2));
            printStream.println(sb2.toString());
            System.out.println("PACKAGEPATH=" + join(str3, linkedHashSet));
        } catch (IOException | ClassNotFoundException | IllegalAccessException | IllegalArgumentException | NoClassDefFoundError | NoSuchMethodException | InvocationTargetException e10) {
            log.error("Failed to execute JavaCPP Loader: " + e10.getMessage());
            throw new MojoExecutionException("Failed to execute JavaCPP Loader", e10);
        }
    }

    public String join(String str, Iterable<String> iterable) {
        Iterator<String> it = iterable.iterator();
        String strM3847a = "";
        while (it.hasNext()) {
            strM3847a = C2446B.m3847a(C1491f.m2562c(strM3847a), strM3847a.length() > 0 ? str : "", it.next());
        }
        return strM3847a;
    }
}
