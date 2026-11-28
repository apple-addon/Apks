package org.bytedeco.javacpp;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class ClassProperties extends java.util.HashMap<java.lang.String, java.util.List<java.lang.String>> {
    private static final org.bytedeco.javacpp.tools.Logger logger = null;
    java.lang.String[] defaultNames;
    java.util.List<java.lang.Class> effectiveClasses;
    java.util.List<java.lang.Class> inheritedClasses;
    boolean loaded;
    java.lang.String pathSeparator;
    java.lang.String platform;
    java.lang.String platformExtension;
    java.lang.String platformRoot;

    static {
            java.lang.Class<org.bytedeco.javacpp.ClassProperties> r0 = org.bytedeco.javacpp.ClassProperties.class
            org.bytedeco.javacpp.tools.Logger r0 = org.bytedeco.javacpp.tools.Logger.create(r0)
            org.bytedeco.javacpp.ClassProperties.logger = r0
            return
    }

    public ClassProperties() {
            r2 = this;
            r2.<init>()
            r0 = 0
            java.lang.String[] r1 = new java.lang.String[r0]
            r2.defaultNames = r1
            r1 = 0
            r2.inheritedClasses = r1
            r2.effectiveClasses = r1
            r2.loaded = r0
            return
    }

    public ClassProperties(java.util.Properties r5) {
            r4 = this;
            r4.<init>()
            r0 = 0
            java.lang.String[] r1 = new java.lang.String[r0]
            r4.defaultNames = r1
            r1 = 0
            r4.inheritedClasses = r1
            r4.effectiveClasses = r1
            r4.loaded = r0
            java.lang.String r0 = "platform"
            java.lang.String r0 = r5.getProperty(r0)
            r4.platform = r0
            java.lang.String r0 = "platform.extension"
            java.lang.String r1 = r5.getProperty(r0)
            r4.platformExtension = r1
            java.lang.String r1 = "platform.root"
            java.lang.String r1 = r5.getProperty(r1)
            r4.platformRoot = r1
            java.lang.String r1 = "platform.path.separator"
            java.lang.String r1 = r5.getProperty(r1)
            r4.pathSeparator = r1
            java.lang.String r1 = r4.platformRoot
            if (r1 == 0) goto L39
            int r1 = r1.length()
            if (r1 != 0) goto L3d
        L39:
            java.lang.String r1 = "."
            r4.platformRoot = r1
        L3d:
            java.lang.String r1 = r4.platformRoot
            java.lang.String r2 = java.io.File.separator
            boolean r1 = r1.endsWith(r2)
            if (r1 != 0) goto L54
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r3 = r4.platformRoot
            java.lang.String r1 = J3.B.a(r1, r3, r2)
            r4.platformRoot = r1
        L54:
            java.util.Set r5 = r5.entrySet()
            java.util.Iterator r5 = r5.iterator()
        L5c:
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto L11c
            java.lang.Object r1 = r5.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r1 = r1.getValue()
            java.lang.String r1 = (java.lang.String) r1
            if (r1 == 0) goto L5c
            int r3 = r1.length()
            if (r3 != 0) goto L7d
            goto L5c
        L7d:
            java.lang.String r3 = "platform.includepath"
            boolean r3 = r2.equals(r3)
            if (r3 != 0) goto L111
            java.lang.String r3 = "platform.includeresource"
            boolean r3 = r2.equals(r3)
            if (r3 != 0) goto L111
            java.lang.String r3 = "platform.include"
            boolean r3 = r2.equals(r3)
            if (r3 != 0) goto L111
            java.lang.String r3 = "platform.linkpath"
            boolean r3 = r2.equals(r3)
            if (r3 != 0) goto L111
            java.lang.String r3 = "platform.linkresource"
            boolean r3 = r2.equals(r3)
            if (r3 != 0) goto L111
            java.lang.String r3 = "platform.link"
            boolean r3 = r2.equals(r3)
            if (r3 != 0) goto L111
            java.lang.String r3 = "platform.preloadpath"
            boolean r3 = r2.equals(r3)
            if (r3 != 0) goto L111
            java.lang.String r3 = "platform.preloadresource"
            boolean r3 = r2.equals(r3)
            if (r3 != 0) goto L111
            java.lang.String r3 = "platform.preload"
            boolean r3 = r2.equals(r3)
            if (r3 != 0) goto L111
            java.lang.String r3 = "platform.resourcepath"
            boolean r3 = r2.equals(r3)
            if (r3 != 0) goto L111
            java.lang.String r3 = "platform.resource"
            boolean r3 = r2.equals(r3)
            if (r3 != 0) goto L111
            java.lang.String r3 = "platform.frameworkpath"
            boolean r3 = r2.equals(r3)
            if (r3 != 0) goto L111
            java.lang.String r3 = "platform.framework"
            boolean r3 = r2.equals(r3)
            if (r3 != 0) goto L111
            java.lang.String r3 = "platform.executablepath"
            boolean r3 = r2.equals(r3)
            if (r3 != 0) goto L111
            java.lang.String r3 = "platform.executable"
            boolean r3 = r2.equals(r3)
            if (r3 != 0) goto L111
            java.lang.String r3 = "platform.compiler.*"
            boolean r3 = r2.equals(r3)
            if (r3 != 0) goto L111
            java.lang.String r3 = "platform.library.suffix"
            boolean r3 = r2.equals(r3)
            if (r3 != 0) goto L111
            boolean r3 = r2.equals(r0)
            if (r3 == 0) goto L10c
            goto L111
        L10c:
            r4.setProperty(r2, r1)
            goto L5c
        L111:
            java.lang.String r3 = r4.pathSeparator
            java.lang.String[] r1 = r1.split(r3)
            r4.addAll(r2, r1)
            goto L5c
        L11c:
            return
    }

    public void addAll(java.lang.String r4, java.util.Collection<java.lang.String> r5) {
            r3 = this;
            if (r5 == 0) goto L70
            java.lang.String r0 = "platform.compiler"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L2d
            java.lang.String r0 = "platform.sysroot"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L2d
            java.lang.String r0 = "platform.toolchain"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L2d
            java.lang.String r0 = "platform.includepath"
            boolean r0 = r4.equals(r0)
            if (r0 != 0) goto L2d
            java.lang.String r0 = "platform.linkpath"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L2b
            goto L2d
        L2b:
            r0 = 0
            goto L2f
        L2d:
            java.lang.String r0 = r3.platformRoot
        L2f:
            java.util.List r3 = r3.get(r4)
            java.util.Iterator r4 = r5.iterator()
        L37:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L70
            java.lang.Object r5 = r4.next()
            java.lang.String r5 = (java.lang.String) r5
            if (r5 != 0) goto L46
            goto L37
        L46:
            if (r0 == 0) goto L66
            java.io.File r1 = new java.io.File
            r1.<init>(r5)
            boolean r1 = r1.isAbsolute()
            if (r1 != 0) goto L66
            java.io.File r1 = new java.io.File
            java.lang.String r2 = r0.concat(r5)
            r1.<init>(r2)
            boolean r1 = r1.exists()
            if (r1 == 0) goto L66
            java.lang.String r5 = r0.concat(r5)
        L66:
            boolean r1 = r3.contains(r5)
            if (r1 != 0) goto L37
            r3.add(r5)
            goto L37
        L70:
            return
    }

    public void addAll(java.lang.String r1, java.lang.String... r2) {
            r0 = this;
            if (r2 == 0) goto L9
            java.util.List r2 = java.util.Arrays.asList(r2)
            r0.addAll(r1, r2)
        L9:
            return
    }

    public java.util.List<java.lang.String> get(java.lang.String r2) {
            r1 = this;
            java.lang.Object r0 = super.get(r2)
            java.util.List r0 = (java.util.List) r0
            if (r0 != 0) goto L10
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.put(r2, r0)
        L10:
            return r0
    }

    public java.util.List<java.lang.Class> getEffectiveClasses() {
            r0 = this;
            java.util.List<java.lang.Class> r0 = r0.effectiveClasses
            return r0
    }

    public java.util.List<java.lang.Class> getInheritedClasses() {
            r0 = this;
            java.util.List<java.lang.Class> r0 = r0.inheritedClasses
            return r0
    }

    public java.lang.String getProperty(java.lang.String r2) {
            r1 = this;
            r0 = 0
            java.lang.String r1 = r1.getProperty(r2, r0)
            return r1
    }

    public java.lang.String getProperty(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            java.util.List r0 = r0.get(r1)
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto Lb
            return r2
        Lb:
            r1 = 0
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    public boolean isLoaded() {
            r0 = this;
            boolean r0 = r0.loaded
            return r0
    }

    public void load(java.lang.Class r43, boolean r44) {
            r42 = this;
            r1 = r42
            r0 = r44
            java.lang.Class r2 = org.bytedeco.javacpp.Loader.getEnclosingClass(r43)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r4 = 0
            r3.add(r4, r2)
        L11:
            java.lang.Class<org.bytedeco.javacpp.annotation.Properties> r5 = org.bytedeco.javacpp.annotation.Properties.class
            boolean r6 = r2.isAnnotationPresent(r5)
            java.lang.Class<org.bytedeco.javacpp.annotation.Platform> r7 = org.bytedeco.javacpp.annotation.Platform.class
            if (r6 != 0) goto L3f
            boolean r6 = r2.isAnnotationPresent(r7)
            if (r6 != 0) goto L3f
            java.lang.Class r6 = r2.getSuperclass()
            if (r6 == 0) goto L3f
            java.lang.Class r6 = r2.getSuperclass()
            java.lang.Class<java.lang.Object> r8 = java.lang.Object.class
            if (r6 == r8) goto L3f
            java.lang.Class r6 = r2.getSuperclass()
            java.lang.Class<org.bytedeco.javacpp.Pointer> r8 = org.bytedeco.javacpp.Pointer.class
            if (r6 == r8) goto L3f
            java.lang.Class r2 = r2.getSuperclass()
            r3.add(r4, r2)
            goto L11
        L3f:
            java.util.List<java.lang.Class> r6 = r1.effectiveClasses
            if (r6 != 0) goto L45
            r1.effectiveClasses = r3
        L45:
            java.lang.annotation.Annotation r3 = r2.getAnnotation(r5)
            org.bytedeco.javacpp.annotation.Properties r3 = (org.bytedeco.javacpp.annotation.Properties) r3
            java.lang.annotation.Annotation r5 = r2.getAnnotation(r7)
            org.bytedeco.javacpp.annotation.Platform r5 = (org.bytedeco.javacpp.annotation.Platform) r5
            java.lang.String r6 = "global"
            if (r3 == 0) goto Lfd
            java.lang.Class[] r7 = r3.inherit()
            if (r0 == 0) goto L81
            if (r7 == 0) goto L81
            java.util.List<java.lang.Class> r8 = r1.inheritedClasses
            if (r8 != 0) goto L68
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            r1.inheritedClasses = r8
        L68:
            int r8 = r7.length
            r9 = r4
        L6a:
            if (r9 >= r8) goto L81
            r10 = r7[r9]
            r1.load(r10, r0)
            java.util.List<java.lang.Class> r11 = r1.inheritedClasses
            boolean r11 = r11.contains(r10)
            if (r11 != 0) goto L7e
            java.util.List<java.lang.Class> r11 = r1.inheritedClasses
            r11.add(r10)
        L7e:
            int r9 = r9 + 1
            goto L6a
        L81:
            java.lang.String r0 = r3.target()
            java.lang.String r7 = r3.global()
            int r8 = r7.length()
            java.lang.String r9 = "."
            if (r8 != 0) goto L93
            r7 = r0
            goto Lb0
        L93:
            int r8 = r0.length()
            if (r8 != 0) goto L9b
            r0 = r7
            goto Lb0
        L9b:
            int r8 = r0.length()
            if (r8 <= 0) goto Lab
            boolean r8 = r7.contains(r9)
            if (r8 != 0) goto Lab
            java.lang.String r7 = J3.C1334e.a(r0, r9, r7)
        Lab:
            r41 = r7
            r7 = r0
            r0 = r41
        Lb0:
            int r8 = r7.length()
            if (r8 <= 0) goto Lbf
            java.lang.String r8 = "target"
            java.lang.String[] r10 = new java.lang.String[]{r7}
            r1.addAll(r8, r10)
        Lbf:
            int r8 = r0.length()
            if (r8 <= 0) goto Lcc
            java.lang.String[] r8 = new java.lang.String[]{r0}
            r1.addAll(r6, r8)
        Lcc:
            java.lang.String r8 = r3.helper()
            int r10 = r8.length()
            if (r10 <= 0) goto Le0
            boolean r10 = r8.contains(r9)
            if (r10 != 0) goto Le0
            java.lang.String r8 = J3.C1334e.a(r7, r9, r8)
        Le0:
            int r7 = r8.length()
            if (r7 <= 0) goto Lef
            java.lang.String r7 = "helper"
            java.lang.String[] r8 = new java.lang.String[]{r8}
            r1.addAll(r7, r8)
        Lef:
            java.lang.String[] r7 = r3.names()
            int r8 = r7.length
            if (r8 <= 0) goto Lf8
            r1.defaultNames = r7
        Lf8:
            org.bytedeco.javacpp.annotation.Platform[] r7 = r3.value()
            goto Lff
        Lfd:
            r0 = 0
            r7 = r0
        Lff:
            r8 = 1
            if (r5 == 0) goto L115
            if (r7 != 0) goto L109
            org.bytedeco.javacpp.annotation.Platform[] r7 = new org.bytedeco.javacpp.annotation.Platform[r8]
            r7[r4] = r5
            goto L115
        L109:
            int r9 = r7.length
            int r9 = r9 + r8
            java.lang.Object[] r7 = java.util.Arrays.copyOf(r7, r9)
            org.bytedeco.javacpp.annotation.Platform[] r7 = (org.bytedeco.javacpp.annotation.Platform[]) r7
            int r9 = r7.length
            int r9 = r9 - r8
            r7[r9] = r5
        L115:
            if (r7 == 0) goto L123
            int r9 = r7.length
            if (r3 == 0) goto L11e
            if (r5 == 0) goto L11e
            r3 = r8
            goto L11f
        L11e:
            r3 = r4
        L11f:
            if (r9 <= r3) goto L123
            r3 = r8
            goto L124
        L123:
            r3 = r4
        L124:
            java.lang.String[] r5 = new java.lang.String[r4]
            java.lang.String[] r9 = new java.lang.String[r4]
            java.lang.String[] r10 = new java.lang.String[r4]
            java.lang.String[] r11 = new java.lang.String[r4]
            java.lang.String[] r12 = new java.lang.String[r4]
            java.lang.String[] r13 = new java.lang.String[r4]
            java.lang.String[] r14 = new java.lang.String[r4]
            java.lang.String[] r15 = new java.lang.String[r4]
            r44 = r8
            java.lang.String[] r8 = new java.lang.String[r4]
            r16 = r3
            java.lang.String[] r3 = new java.lang.String[r4]
            r17 = r3
            java.lang.String[] r3 = new java.lang.String[r4]
            r18 = r3
            java.lang.String[] r3 = new java.lang.String[r4]
            r19 = r3
            java.lang.String[] r3 = new java.lang.String[r4]
            r20 = r3
            java.lang.String[] r3 = new java.lang.String[r4]
            r21 = r3
            java.lang.String[] r3 = new java.lang.String[r4]
            r22 = r3
            java.lang.String[] r3 = new java.lang.String[r4]
            r23 = r3
            java.lang.String[] r3 = new java.lang.String[r4]
            r24 = r3
            java.lang.String[] r3 = new java.lang.String[r4]
            r25 = r3
            java.lang.String[] r3 = new java.lang.String[r4]
            r26 = r3
            java.lang.String[] r3 = new java.lang.String[r4]
            r27 = r3
            java.lang.String[] r3 = new java.lang.String[r4]
            java.lang.String r4 = r2.getSimpleName()
            r29 = r3
            java.lang.String r3 = "jni"
            java.lang.String r4 = r3.concat(r4)
            r30 = r4
            r4 = 46
            if (r16 == 0) goto L199
            if (r0 == 0) goto L1c4
            int r6 = r0.length()
            if (r6 <= 0) goto L1c4
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>(r3)
            int r3 = r0.lastIndexOf(r4)
            int r3 = r3 + 1
            java.lang.String r0 = r0.substring(r3)
            r6.append(r0)
            java.lang.String r0 = r6.toString()
            goto L1c6
        L199:
            java.util.List r0 = r1.get(r6)
            if (r0 == 0) goto L1c4
            int r6 = r0.size()
            if (r6 <= 0) goto L1c4
            r6 = r44
            java.lang.Object r0 = J3.C1366x.b(r6, r0)
            java.lang.String r0 = (java.lang.String) r0
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>(r3)
            int r3 = r0.lastIndexOf(r4)
            int r3 = r3 + 1
            java.lang.String r0 = r0.substring(r3)
            r6.append(r0)
            java.lang.String r0 = r6.toString()
            goto L1c6
        L1c4:
            r0 = r30
        L1c6:
            if (r7 == 0) goto L1c9
            goto L1cc
        L1c9:
            r3 = 0
            org.bytedeco.javacpp.annotation.Platform[] r7 = new org.bytedeco.javacpp.annotation.Platform[r3]
        L1cc:
            int r3 = r7.length
            r33 = r5
            r34 = r8
            r35 = r9
            r36 = r10
            r37 = r11
            r38 = r12
            r39 = r13
            r4 = r14
            r5 = r17
            r6 = r18
            r8 = r19
            r9 = r20
            r10 = r21
            r11 = r22
            r12 = r23
            r13 = r24
            r14 = r25
            r32 = r26
            r31 = r29
            r19 = r2
            r18 = r7
            r7 = r15
            r15 = r27
            r2 = 0
        L1fa:
            if (r2 >= r3) goto L3cf
            r20 = r18[r2]
            r21 = r2
            java.lang.String[] r2 = r20.value()
            int r2 = r2.length
            if (r2 <= 0) goto L20e
            java.lang.String[] r2 = r20.value()
        L20b:
            r22 = r3
            goto L211
        L20e:
            java.lang.String[] r2 = r1.defaultNames
            goto L20b
        L211:
            java.lang.String[] r3 = r20.not()
            r23 = r0
            java.lang.String[] r0 = r20.pattern()
            java.lang.String[][] r0 = new java.lang.String[][]{r2, r3, r0}
            r2 = 3
            boolean[] r3 = new boolean[r2]
            r28 = 0
            r3[r28] = r28
            r24 = 1
            r3[r24] = r28
            r2 = 2
            r3[r2] = r28
            r24 = r0
            r2 = 0
        L230:
            r0 = 3
            if (r2 >= r0) goto L26d
            r0 = r24[r2]
            r27 = r3
            int r3 = r0.length
            r29 = r0
            r0 = 0
        L23b:
            if (r0 >= r3) goto L268
            r30 = r0
            r0 = r29[r30]
            r40 = r3
            r3 = 2
            if (r2 >= r3) goto L251
            java.lang.String r3 = r1.platform
            boolean r3 = r3.startsWith(r0)
            if (r3 != 0) goto L24f
            goto L251
        L24f:
            r0 = 1
            goto L260
        L251:
            int r3 = r0.length()
            if (r3 <= 0) goto L263
            java.lang.String r3 = r1.platform
            boolean r0 = r3.matches(r0)
            if (r0 == 0) goto L263
            goto L24f
        L260:
            r27[r2] = r0
            goto L268
        L263:
            int r0 = r30 + 1
            r3 = r40
            goto L23b
        L268:
            int r2 = r2 + 1
            r3 = r27
            goto L230
        L26d:
            r27 = r3
            r28 = 0
            r0 = r24[r28]
            int r0 = r0.length
            if (r0 == 0) goto L27a
            boolean r0 = r27[r28]
            if (r0 == 0) goto L2d0
        L27a:
            r0 = 1
            r2 = r24[r0]
            int r2 = r2.length
            if (r2 == 0) goto L284
            boolean r2 = r27[r0]
            if (r2 != 0) goto L2d0
        L284:
            r25 = 2
            r2 = r24[r25]
            int r2 = r2.length
            if (r2 == 0) goto L28f
            boolean r2 = r27[r25]
            if (r2 == 0) goto L2d0
        L28f:
            java.lang.String[] r2 = r20.extension()
            int r2 = r2.length
            if (r2 == 0) goto L2a3
            boolean r2 = org.bytedeco.javacpp.Loader.isLoadLibraries()
            if (r2 == 0) goto L2a1
            java.lang.String r2 = r1.platformExtension
            if (r2 != 0) goto L2a1
            goto L2a3
        L2a1:
            r2 = 0
            goto L2a4
        L2a3:
            r2 = r0
        L2a4:
            java.lang.String[] r3 = r20.extension()
            int r0 = r3.length
            r24 = r2
            r2 = 0
        L2ac:
            if (r2 >= r0) goto L2ce
            r25 = r0
            r0 = r3[r2]
            r26 = r2
            java.lang.String r2 = r1.platformExtension
            if (r2 == 0) goto L2c9
            int r2 = r2.length()
            if (r2 <= 0) goto L2c9
            java.lang.String r2 = r1.platformExtension
            boolean r0 = r2.endsWith(r0)
            if (r0 == 0) goto L2c9
            r24 = 1
            goto L2ce
        L2c9:
            int r2 = r26 + 1
            r0 = r25
            goto L2ac
        L2ce:
            if (r24 != 0) goto L2d4
        L2d0:
            r0 = r23
            goto L3c9
        L2d4:
            java.lang.String[] r0 = r20.pragma()
            int r0 = r0.length
            if (r0 <= 0) goto L2df
            java.lang.String[] r33 = r20.pragma()
        L2df:
            java.lang.String[] r0 = r20.define()
            int r0 = r0.length
            if (r0 <= 0) goto L2ea
            java.lang.String[] r35 = r20.define()
        L2ea:
            java.lang.String[] r0 = r20.exclude()
            int r0 = r0.length
            if (r0 <= 0) goto L2f5
            java.lang.String[] r36 = r20.exclude()
        L2f5:
            java.lang.String[] r0 = r20.include()
            int r0 = r0.length
            if (r0 <= 0) goto L300
            java.lang.String[] r37 = r20.include()
        L300:
            java.lang.String[] r0 = r20.cinclude()
            int r0 = r0.length
            if (r0 <= 0) goto L30b
            java.lang.String[] r38 = r20.cinclude()
        L30b:
            java.lang.String[] r0 = r20.includepath()
            int r0 = r0.length
            if (r0 <= 0) goto L316
            java.lang.String[] r39 = r20.includepath()
        L316:
            java.lang.String[] r0 = r20.includeresource()
            int r0 = r0.length
            if (r0 <= 0) goto L321
            java.lang.String[] r4 = r20.includeresource()
        L321:
            java.lang.String[] r0 = r20.compiler()
            int r0 = r0.length
            if (r0 <= 0) goto L32c
            java.lang.String[] r7 = r20.compiler()
        L32c:
            java.lang.String[] r0 = r20.linkpath()
            int r0 = r0.length
            if (r0 <= 0) goto L337
            java.lang.String[] r34 = r20.linkpath()
        L337:
            java.lang.String[] r0 = r20.linkresource()
            int r0 = r0.length
            if (r0 <= 0) goto L342
            java.lang.String[] r5 = r20.linkresource()
        L342:
            java.lang.String[] r0 = r20.link()
            int r0 = r0.length
            if (r0 <= 0) goto L34d
            java.lang.String[] r6 = r20.link()
        L34d:
            java.lang.String[] r0 = r20.frameworkpath()
            int r0 = r0.length
            if (r0 <= 0) goto L358
            java.lang.String[] r8 = r20.frameworkpath()
        L358:
            java.lang.String[] r0 = r20.framework()
            int r0 = r0.length
            if (r0 <= 0) goto L363
            java.lang.String[] r9 = r20.framework()
        L363:
            java.lang.String[] r0 = r20.preloadresource()
            int r0 = r0.length
            if (r0 <= 0) goto L36e
            java.lang.String[] r11 = r20.preloadresource()
        L36e:
            java.lang.String[] r0 = r20.preloadpath()
            int r0 = r0.length
            if (r0 <= 0) goto L379
            java.lang.String[] r10 = r20.preloadpath()
        L379:
            java.lang.String[] r0 = r20.preload()
            int r0 = r0.length
            if (r0 <= 0) goto L384
            java.lang.String[] r12 = r20.preload()
        L384:
            java.lang.String[] r0 = r20.resourcepath()
            int r0 = r0.length
            if (r0 <= 0) goto L38f
            java.lang.String[] r13 = r20.resourcepath()
        L38f:
            java.lang.String[] r0 = r20.resource()
            int r0 = r0.length
            if (r0 <= 0) goto L39a
            java.lang.String[] r14 = r20.resource()
        L39a:
            java.lang.String[] r0 = r20.extension()
            int r0 = r0.length
            if (r0 <= 0) goto L3a5
            java.lang.String[] r32 = r20.extension()
        L3a5:
            java.lang.String[] r0 = r20.executablepath()
            int r0 = r0.length
            if (r0 <= 0) goto L3b0
            java.lang.String[] r15 = r20.executablepath()
        L3b0:
            java.lang.String[] r0 = r20.executable()
            int r0 = r0.length
            if (r0 <= 0) goto L3bb
            java.lang.String[] r31 = r20.executable()
        L3bb:
            java.lang.String r0 = r20.library()
            int r0 = r0.length()
            if (r0 <= 0) goto L2d0
            java.lang.String r0 = r20.library()
        L3c9:
            int r2 = r21 + 1
            r3 = r22
            goto L1fa
        L3cf:
            r23 = r0
            r3 = 0
        L3d2:
            int r0 = r4.length
            java.lang.String r2 = "/"
            if (r3 >= r0) goto L42a
            r0 = r4[r3]
            boolean r18 = r0.startsWith(r2)
            if (r18 != 0) goto L419
            r18 = r3
            java.lang.String r3 = r43.getName()
            r21 = r14
            r20 = r15
            r14 = 47
            r15 = 46
            java.lang.String r3 = r3.replace(r15, r14)
            int r14 = r3.lastIndexOf(r14)
            if (r14 < 0) goto L410
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>()
            int r14 = r14 + 1
            r22 = r13
            r13 = 0
            java.lang.String r3 = r3.substring(r13, r14)
            r15.append(r3)
            r15.append(r0)
            java.lang.String r0 = r15.toString()
            goto L412
        L410:
            r22 = r13
        L412:
            java.lang.String r0 = A.b.e(r2, r0)
            r4[r18] = r0
            goto L421
        L419:
            r18 = r3
            r22 = r13
            r21 = r14
            r20 = r15
        L421:
            int r3 = r18 + 1
            r15 = r20
            r14 = r21
            r13 = r22
            goto L3d2
        L42a:
            r22 = r13
            r21 = r14
            r20 = r15
            r3 = 0
        L431:
            int r0 = r5.length
            if (r3 >= r0) goto L478
            r0 = r5[r3]
            boolean r13 = r0.startsWith(r2)
            if (r13 != 0) goto L471
            java.lang.String r13 = r43.getName()
            r14 = 47
            r15 = 46
            java.lang.String r13 = r13.replace(r15, r14)
            int r17 = r13.lastIndexOf(r14)
            if (r17 < 0) goto L467
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            int r15 = r17 + 1
            r17 = r3
            r3 = 0
            java.lang.String r13 = r13.substring(r3, r15)
            r14.append(r13)
            r14.append(r0)
            java.lang.String r0 = r14.toString()
            goto L46a
        L467:
            r17 = r3
            r3 = 0
        L46a:
            java.lang.String r0 = A.b.e(r2, r0)
            r5[r17] = r0
            goto L474
        L471:
            r17 = r3
            r3 = 0
        L474:
            int r0 = r17 + 1
            r3 = r0
            goto L431
        L478:
            java.lang.String r0 = "platform.pragma"
            r2 = r33
            r1.addAll(r0, r2)
            java.lang.String r0 = "platform.define"
            r2 = r35
            r1.addAll(r0, r2)
            java.lang.String r0 = "platform.exclude"
            r2 = r36
            r1.addAll(r0, r2)
            java.lang.String r0 = "platform.include"
            r2 = r37
            r1.addAll(r0, r2)
            java.lang.String r0 = "platform.cinclude"
            r2 = r38
            r1.addAll(r0, r2)
            java.lang.String r0 = "platform.includepath"
            r13 = r39
            r1.addAll(r0, r13)
            java.lang.String r0 = "platform.includeresource"
            r1.addAll(r0, r4)
            java.lang.String r0 = "platform.compiler.*"
            r1.addAll(r0, r7)
            java.lang.String r0 = "platform.linkpath"
            r2 = r34
            r1.addAll(r0, r2)
            java.lang.String r0 = "platform.linkresource"
            r1.addAll(r0, r5)
            java.lang.String r0 = "platform.link"
            r1.addAll(r0, r6)
            java.lang.String r0 = "platform.frameworkpath"
            r1.addAll(r0, r8)
            java.lang.String r0 = "platform.framework"
            r1.addAll(r0, r9)
            java.lang.String r0 = "platform.preloadresource"
            r1.addAll(r0, r11)
            java.lang.String r0 = "platform.preloadpath"
            r1.addAll(r0, r10)
            java.lang.String r0 = "platform.preload"
            r1.addAll(r0, r12)
            java.lang.String r0 = "platform.resourcepath"
            r13 = r22
            r1.addAll(r0, r13)
            java.lang.String r0 = "platform.resource"
            r14 = r21
            r1.addAll(r0, r14)
            java.lang.String r0 = r1.platformExtension
            if (r0 == 0) goto L4ee
            int r0 = r0.length()
            if (r0 != 0) goto L4f5
        L4ee:
            java.lang.String r0 = "platform.extension"
            r2 = r32
            r1.addAll(r0, r2)
        L4f5:
            java.lang.String r0 = "platform.executablepath"
            r15 = r20
            r1.addAll(r0, r15)
            java.lang.String r0 = "platform.executable"
            r2 = r31
            r1.addAll(r0, r2)
            java.lang.String r0 = "platform.library"
            if (r16 != 0) goto L513
            java.lang.String r2 = ""
            java.lang.String r2 = r1.getProperty(r0, r2)
            int r2 = r2.length()
            if (r2 != 0) goto L518
        L513:
            r2 = r23
            r1.setProperty(r0, r2)
        L518:
            java.lang.Class<org.bytedeco.javacpp.LoadEnabled> r0 = org.bytedeco.javacpp.LoadEnabled.class
            r2 = r19
            boolean r0 = r0.isAssignableFrom(r2)
            if (r0 == 0) goto L548
            java.lang.Object r0 = r2.newInstance()     // Catch: java.lang.Throwable -> L52c
            org.bytedeco.javacpp.LoadEnabled r0 = (org.bytedeco.javacpp.LoadEnabled) r0     // Catch: java.lang.Throwable -> L52c
            r0.init(r1)     // Catch: java.lang.Throwable -> L52c
            goto L548
        L52c:
            r0 = move-exception
            org.bytedeco.javacpp.tools.Logger r3 = org.bytedeco.javacpp.ClassProperties.logger
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Could not create an instance of "
            r4.<init>(r5)
            r4.append(r2)
            java.lang.String r2 = ": "
            r4.append(r2)
            r4.append(r0)
            java.lang.String r0 = r4.toString()
            r3.warn(r0)
        L548:
            boolean r0 = r1.loaded
            r0 = r0 | r16
            r1.loaded = r0
            return
    }

    public java.lang.String setProperty(java.lang.String r3, java.lang.String r4) {
            r2 = this;
            java.util.List r0 = r2.get(r3)
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto Lc
            r1 = 0
            goto L13
        Lc:
            r1 = 0
            java.lang.Object r1 = r0.get(r1)
            java.lang.String r1 = (java.lang.String) r1
        L13:
            r0.clear()
            java.lang.String[] r4 = new java.lang.String[]{r4}
            r2.addAll(r3, r4)
            return r1
    }
}
