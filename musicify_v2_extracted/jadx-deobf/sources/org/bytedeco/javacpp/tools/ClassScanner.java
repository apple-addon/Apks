package org.bytedeco.javacpp.tools;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.util.Arrays;
import java.util.Collection;
import java.util.Enumeration;
import java.util.jar.JarEntry;
import java.util.jar.JarFile;
import p000A.C0002c;
import p133G3.C1491f;
import p195J3.C2454F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
class ClassScanner {
    final ClassFilter classFilter;
    final Collection<Class> classes;
    final UserClassLoader loader;
    final Logger logger;

    public ClassScanner(Logger logger, Collection<Class> collection, UserClassLoader userClassLoader) {
        this(logger, collection, userClassLoader, null);
    }

    public void addClass(String str) throws ClassNotFoundException, NoClassDefFoundError {
        if (str == null) {
            return;
        }
        if (str.endsWith(".class")) {
            str = C2454F.m3865c(6, 0, str);
        }
        addClass(Class.forName(str, false, this.loader));
    }

    public void addClassOrPackage(String str) throws IOException, ClassNotFoundException, NoClassDefFoundError {
        if (str == null) {
            return;
        }
        String strReplace = str.replace('/', '.');
        if (strReplace.endsWith(".**")) {
            addPackage(C2454F.m3865c(3, 0, strReplace), true);
        } else if (strReplace.endsWith(".*")) {
            addPackage(C2454F.m3865c(2, 0, strReplace), false);
        } else {
            addClass(strReplace);
        }
    }

    public void addMatchingDir(String str, File file, String str2, boolean z10) throws ClassNotFoundException, IOException, NoClassDefFoundError {
        String string;
        File[] fileArrListFiles = file.listFiles();
        Arrays.sort(fileArrListFiles);
        for (File file2 : fileArrListFiles) {
            if (str == null) {
                string = file2.getName();
            } else {
                StringBuilder sbM2562c = C1491f.m2562c(str);
                sbM2562c.append(file2.getName());
                string = sbM2562c.toString();
            }
            if (file2.isDirectory()) {
                addMatchingDir(C0002c.m10d(string, "/"), file2, str2, z10);
            } else {
                addMatchingFile(string, str2, z10, Files.readAllBytes(file2.toPath()));
            }
        }
    }

    public void addMatchingFile(String str, String str2, boolean z10, byte... bArr) throws ClassNotFoundException, NoClassDefFoundError {
        if (str == null || !str.endsWith(".class") || str.contains("-")) {
            return;
        }
        ClassFilter classFilter = this.classFilter;
        if (classFilter == null || classFilter.keep(str, bArr)) {
            if (str2 == null || ((z10 && str.startsWith(str2)) || str.regionMatches(0, str2, 0, Math.max(str.lastIndexOf(47), str2.lastIndexOf(47))))) {
                addClass(str.replace('/', '.'));
            }
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0092 */
    /* JADX WARN: Code restructure failed: missing block: B:82:?, code lost:
    
        throw r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void addPackage(String str, boolean z10) throws IOException, ClassNotFoundException, NoClassDefFoundError {
        String[] paths = this.loader.getPaths();
        String str2 = (str == null || str.length() <= 0) ? str : str.replace('.', '/') + "/";
        int size = this.classes.size();
        for (String str3 : paths) {
            File file = new File(str3);
            if (file.isDirectory()) {
                addMatchingDir(null, file, str2, z10);
            } else {
                JarFile jarFile = new JarFile(file);
                Enumeration<JarEntry> enumerationEntries = jarFile.entries();
                while (enumerationEntries.hasMoreElements()) {
                    JarEntry jarEntryNextElement = enumerationEntries.nextElement();
                    String name = jarEntryNextElement.getName();
                    long size2 = jarEntryNextElement.getSize();
                    jarEntryNextElement.getTime();
                    if (size2 > 0) {
                        InputStream inputStream = jarFile.getInputStream(jarEntryNextElement);
                        int i10 = (int) size2;
                        try {
                            byte[] bArr = new byte[i10];
                            int i11 = 0;
                            while (i11 < i10) {
                                int i12 = inputStream.read(bArr, i11, i10 - i11);
                                if (i12 < 0) {
                                    break;
                                } else {
                                    i11 += i12;
                                }
                            }
                            addMatchingFile(name, str2, z10, bArr);
                            if (inputStream != null) {
                                inputStream.close();
                            }
                        } catch (Throwable th2) {
                            if (inputStream == null) {
                                throw th2;
                            }
                            try {
                                inputStream.close();
                                throw th2;
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                                throw th2;
                            }
                        }
                    }
                }
                jarFile.close();
            }
        }
        if (this.classes.size() == 0 && (str == null || str.length() == 0)) {
            this.logger.warn("No classes found in the unnamed package");
        } else {
            if (size != this.classes.size() || str == null) {
                return;
            }
            this.logger.warn("No classes found in package ".concat(str));
        }
    }

    public UserClassLoader getClassLoader() {
        return this.loader;
    }

    public Collection<Class> getClasses() {
        return this.classes;
    }

    public ClassScanner(Logger logger, Collection<Class> collection, UserClassLoader userClassLoader, ClassFilter classFilter) {
        this.logger = logger;
        this.classes = collection;
        this.loader = userClassLoader;
        this.classFilter = classFilter;
    }

    public void addClass(Class cls) {
        if (this.classes.contains(cls)) {
            return;
        }
        this.classes.add(cls);
    }
}
