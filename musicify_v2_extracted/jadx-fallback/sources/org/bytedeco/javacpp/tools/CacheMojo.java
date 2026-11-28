package org.bytedeco.javacpp.tools;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@org.apache.maven.plugins.annotations.Mojo(defaultPhase = org.apache.maven.plugins.annotations.LifecyclePhase.NONE, name = "cache", requiresDependencyResolution = org.apache.maven.plugins.annotations.ResolutionScope.COMPILE_PLUS_RUNTIME, threadSafe = true)
public class CacheMojo extends org.apache.maven.plugin.AbstractMojo {

    @org.apache.maven.plugins.annotations.Parameter(property = "javacpp.classOrPackageName")
    java.lang.String classOrPackageName;

    @org.apache.maven.plugins.annotations.Parameter(property = "javacpp.classOrPackageNames")
    java.lang.String[] classOrPackageNames;

    @org.apache.maven.plugins.annotations.Parameter(defaultValue = "${plugin}", readonly = true, required = true)
    org.apache.maven.plugin.descriptor.PluginDescriptor plugin;

    @org.apache.maven.plugins.annotations.Parameter(defaultValue = "${project}", readonly = true, required = true)
    org.apache.maven.project.MavenProject project;



    public CacheMojo() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.classOrPackageName = r0
            r1.classOrPackageNames = r0
            return
    }

    public void execute() throws org.apache.maven.plugin.MojoExecutionException {
            r12 = this;
            r0 = 1
            org.apache.maven.plugin.logging.Log r1 = r12.getLog()
            org.bytedeco.javacpp.tools.CacheMojo$1 r2 = new org.bytedeco.javacpp.tools.CacheMojo$1
            r2.<init>(r12, r1)
            org.bytedeco.javacpp.tools.CacheMojo$2 r3 = new org.bytedeco.javacpp.tools.CacheMojo$2
            r3.<init>(r12)
            org.apache.maven.project.MavenProject r4 = r12.project     // Catch: java.lang.Throwable -> L59
            java.util.Set r4 = r4.getArtifacts()     // Catch: java.lang.Throwable -> L59
            java.util.ArrayList r5 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L59
            r5.<init>()     // Catch: java.lang.Throwable -> L59
            org.bytedeco.javacpp.tools.UserClassLoader r6 = new org.bytedeco.javacpp.tools.UserClassLoader     // Catch: java.lang.Throwable -> L59
            r6.<init>()     // Catch: java.lang.Throwable -> L59
            org.bytedeco.javacpp.tools.ClassScanner r7 = new org.bytedeco.javacpp.tools.ClassScanner     // Catch: java.lang.Throwable -> L59
            r7.<init>(r2, r5, r6, r3)     // Catch: java.lang.Throwable -> L59
            org.apache.maven.plugin.descriptor.PluginDescriptor r3 = r12.plugin     // Catch: java.lang.Throwable -> L59
            org.apache.maven.artifact.Artifact r3 = r3.getPluginArtifact()     // Catch: java.lang.Throwable -> L59
            java.io.File r3 = r3.getFile()     // Catch: java.lang.Throwable -> L59
            java.lang.String r3 = r3.getAbsolutePath()     // Catch: java.lang.Throwable -> L59
            java.lang.String[] r3 = new java.lang.String[]{r3}     // Catch: java.lang.Throwable -> L59
            r6.addPaths(r3)     // Catch: java.lang.Throwable -> L59
            java.util.Iterator r3 = r4.iterator()     // Catch: java.lang.Throwable -> L59
        L3d:
            boolean r4 = r3.hasNext()     // Catch: java.lang.Throwable -> L59
            if (r4 == 0) goto L5c
            java.lang.Object r4 = r3.next()     // Catch: java.lang.Throwable -> L59
            org.apache.maven.artifact.Artifact r4 = (org.apache.maven.artifact.Artifact) r4     // Catch: java.lang.Throwable -> L59
            java.io.File r4 = r4.getFile()     // Catch: java.lang.Throwable -> L59
            java.lang.String r4 = r4.getAbsolutePath()     // Catch: java.lang.Throwable -> L59
            java.lang.String[] r4 = new java.lang.String[]{r4}     // Catch: java.lang.Throwable -> L59
            r6.addPaths(r4)     // Catch: java.lang.Throwable -> L59
            goto L3d
        L59:
            r12 = move-exception
            goto L136
        L5c:
            java.lang.String[] r3 = r12.classOrPackageNames     // Catch: java.lang.Throwable -> L59
            java.lang.String r4 = r12.classOrPackageName     // Catch: java.lang.Throwable -> L59
            java.lang.String[] r3 = org.bytedeco.javacpp.tools.BuildMojo.merge(r3, r4)     // Catch: java.lang.Throwable -> L59
            r12.classOrPackageNames = r3     // Catch: java.lang.Throwable -> L59
            r4 = 0
            if (r3 == 0) goto L78
            int r8 = r3.length     // Catch: java.lang.Throwable -> L59
            if (r8 != 0) goto L6d
            goto L78
        L6d:
            int r8 = r3.length     // Catch: java.lang.Throwable -> L59
            r9 = r4
        L6f:
            if (r9 >= r8) goto L7c
            r10 = r3[r9]     // Catch: java.lang.Throwable -> L59
            r7.addClassOrPackage(r10)     // Catch: java.lang.Throwable -> L59
            int r9 = r9 + r0
            goto L6f
        L78:
            r3 = 0
            r7.addPackage(r3, r0)     // Catch: java.lang.Throwable -> L59
        L7c:
            java.util.LinkedHashSet r3 = new java.util.LinkedHashSet     // Catch: java.lang.Throwable -> L59
            r3.<init>()     // Catch: java.lang.Throwable -> L59
            java.util.Iterator r7 = r5.iterator()     // Catch: java.lang.Throwable -> L59
        L85:
            boolean r8 = r7.hasNext()     // Catch: java.lang.Throwable -> L59
            if (r8 == 0) goto Lbf
            java.lang.Object r8 = r7.next()     // Catch: java.lang.Throwable -> L59
            java.lang.Class r8 = (java.lang.Class) r8     // Catch: java.lang.Throwable -> L59
            java.lang.String r9 = "cachePackage"
            java.lang.Class[] r10 = new java.lang.Class[r4]     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.NoSuchMethodException -> L85
            java.lang.reflect.Method r9 = r8.getMethod(r9, r10)     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.NoSuchMethodException -> L85
            java.lang.StringBuilder r10 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.NoSuchMethodException -> L85
            r10.<init>()     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.NoSuchMethodException -> L85
            java.lang.String r11 = "Caching "
            r10.append(r11)     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.NoSuchMethodException -> L85
            r10.append(r8)     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.NoSuchMethodException -> L85
            java.lang.String r10 = r10.toString()     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.NoSuchMethodException -> L85
            r2.info(r10)     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.NoSuchMethodException -> L85
            java.lang.Object[] r10 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.NoSuchMethodException -> L85
            java.lang.Object r8 = r9.invoke(r8, r10)     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.NoSuchMethodException -> L85
            java.io.File r8 = (java.io.File) r8     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.NoSuchMethodException -> L85
            if (r8 == 0) goto L85
            java.lang.String r8 = org.bytedeco.javacpp.Loader.getCanonicalPath(r8)     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.NoSuchMethodException -> L85
            r3.add(r8)     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.NoSuchMethodException -> L85
            goto L85
        Lbf:
            java.lang.String r2 = "org.bytedeco.javacpp.Loader"
            java.lang.Class r2 = java.lang.Class.forName(r2, r0, r6)     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59
            java.lang.String r6 = "load"
            java.lang.Class<java.lang.Class[]> r7 = java.lang.Class[].class
            java.lang.Class[] r7 = new java.lang.Class[]{r7}     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59
            java.lang.reflect.Method r6 = r2.getMethod(r6, r7)     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59
            int r7 = r5.size()     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59
            java.lang.Class[] r7 = new java.lang.Class[r7]     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59
            java.lang.Object[] r5 = r5.toArray(r7)     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59
            java.lang.Object[] r5 = new java.lang.Object[]{r5}     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59
            java.lang.Object r2 = r6.invoke(r2, r5)     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59
            java.lang.String[] r2 = (java.lang.String[]) r2     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59
            java.util.LinkedHashSet r5 = new java.util.LinkedHashSet     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59
            r5.<init>()     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59
            int r6 = r2.length     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59
        Leb:
            if (r4 >= r6) goto Lff
            r7 = r2[r4]     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59
            if (r7 == 0) goto Lfd
            java.io.File r8 = new java.io.File     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59
            r8.<init>(r7)     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59
            java.lang.String r7 = r8.getParent()     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59
            r5.add(r7)     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59
        Lfd:
            int r4 = r4 + r0
            goto Leb
        Lff:
            java.io.PrintStream r0 = java.lang.System.out     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59
            r2.<init>()     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59
            java.lang.String r4 = "PATH="
            r2.append(r4)     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59
            java.lang.String r4 = java.io.File.pathSeparator     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59
            java.lang.String r5 = r12.join(r4, r5)     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59
            r2.append(r5)     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59
            r0.println(r2)     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59
            java.io.PrintStream r0 = java.lang.System.out     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59
            r2.<init>()     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59
            java.lang.String r5 = "PACKAGEPATH="
            r2.append(r5)     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59
            java.lang.String r12 = r12.join(r4, r3)     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59
            r2.append(r12)     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59
            java.lang.String r12 = r2.toString()     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59
            r0.println(r12)     // Catch: java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59 java.lang.Throwable -> L59
            return
        L136:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Failed to execute JavaCPP Loader: "
            r0.<init>(r2)
            java.lang.String r2 = r12.getMessage()
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            r1.error(r0)
            org.apache.maven.plugin.MojoExecutionException r0 = new org.apache.maven.plugin.MojoExecutionException
            java.lang.String r1 = "Failed to execute JavaCPP Loader"
            r0.<init>(r1, r12)
            throw r0
    }

    public java.lang.String join(java.lang.String r4, java.lang.Iterable<java.lang.String> r5) {
            r3 = this;
            java.util.Iterator r3 = r5.iterator()
            java.lang.String r5 = ""
            r0 = r5
        L7:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L25
            java.lang.Object r1 = r3.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.StringBuilder r2 = G3.f.c(r0)
            int r0 = r0.length()
            if (r0 <= 0) goto L1f
            r0 = r4
            goto L20
        L1f:
            r0 = r5
        L20:
            java.lang.String r0 = J3.B.a(r2, r0, r1)
            goto L7
        L25:
            return r0
    }
}
