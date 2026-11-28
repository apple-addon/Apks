package org.bytedeco.javacpp.tools;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
class DeclarationList extends java.util.ArrayList<org.bytedeco.javacpp.tools.Declaration> {
    org.bytedeco.javacpp.tools.Context context;
    java.util.ListIterator<org.bytedeco.javacpp.tools.Info> infoIterator;
    org.bytedeco.javacpp.tools.InfoMap infoMap;
    org.bytedeco.javacpp.tools.DeclarationList inherited;
    java.lang.String spacing;
    org.bytedeco.javacpp.tools.TemplateMap templateMap;

    public DeclarationList() {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.infoMap = r0
            r1.context = r0
            r1.templateMap = r0
            r1.infoIterator = r0
            r1.spacing = r0
            r1.inherited = r0
            return
    }

    public DeclarationList(org.bytedeco.javacpp.tools.DeclarationList r2) {
            r1 = this;
            r1.<init>()
            r0 = 0
            r1.infoMap = r0
            r1.context = r0
            r1.templateMap = r0
            r1.infoIterator = r0
            r1.spacing = r0
            r1.inherited = r2
            return
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean add(java.lang.Object r1) {
            r0 = this;
            org.bytedeco.javacpp.tools.Declaration r1 = (org.bytedeco.javacpp.tools.Declaration) r1
            boolean r0 = r0.add(r1)
            return r0
    }

    public boolean add(org.bytedeco.javacpp.tools.Declaration r2) {
            r1 = this;
            r0 = 0
            boolean r1 = r1.add(r2, r0)
            return r1
    }

    public boolean add(org.bytedeco.javacpp.tools.Declaration r10, java.lang.String r11) {
            r9 = this;
            org.bytedeco.javacpp.tools.TemplateMap r0 = r9.templateMap
            r1 = 0
            r2 = 0
            r3 = 1
            if (r0 == 0) goto L8b
            boolean r0 = r0.empty()
            if (r0 == 0) goto L8b
            boolean r0 = r10.custom
            if (r0 != 0) goto L8b
            org.bytedeco.javacpp.tools.Type r0 = r10.type
            if (r0 != 0) goto L19
            org.bytedeco.javacpp.tools.Declarator r4 = r10.declarator
            if (r4 == 0) goto L8b
        L19:
            java.util.ListIterator<org.bytedeco.javacpp.tools.Info> r4 = r9.infoIterator
            if (r4 != 0) goto L88
            org.bytedeco.javacpp.tools.TemplateMap r4 = r9.templateMap
            r4.type = r0
            org.bytedeco.javacpp.tools.Declarator r5 = r10.declarator
            r4.declarator = r5
            if (r5 == 0) goto L37
            org.bytedeco.javacpp.tools.Type r0 = r5.type
            boolean r0 = r0.constructor
            if (r0 == 0) goto L34
            java.lang.String r0 = r5.cppName
            java.lang.String r0 = org.bytedeco.javacpp.tools.Parser.constructorName(r0)
            goto L39
        L34:
            java.lang.String r0 = r5.cppName
            goto L39
        L37:
            java.lang.String r0 = r0.cppName
        L39:
            java.lang.String[] r11 = new java.lang.String[]{r11, r0}
            r0 = r2
        L3e:
            r4 = 2
            if (r0 >= r4) goto L88
            r4 = r11[r0]
            if (r4 != 0) goto L46
            goto L74
        L46:
            org.bytedeco.javacpp.tools.InfoMap r5 = r9.infoMap
            java.util.List r4 = r5.get(r4)
            java.util.Iterator r5 = r4.iterator()
            r6 = r2
        L51:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L6d
            java.lang.Object r7 = r5.next()
            org.bytedeco.javacpp.tools.Info r7 = (org.bytedeco.javacpp.tools.Info) r7
            java.lang.String[] r8 = r7.javaNames
            if (r8 == 0) goto L64
            int r8 = r8.length
            if (r8 > 0) goto L68
        L64:
            boolean r7 = r7.define
            if (r7 == 0) goto L6a
        L68:
            r7 = r3
            goto L6b
        L6a:
            r7 = r2
        L6b:
            r6 = r6 | r7
            goto L51
        L6d:
            boolean r5 = r10.function
            if (r5 == 0) goto L77
            if (r6 == 0) goto L74
            goto L77
        L74:
            int r0 = r0 + 1
            goto L3e
        L77:
            int r11 = r4.size()
            if (r11 <= 0) goto L86
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>(r4)
            java.util.ListIterator r1 = r11.listIterator()
        L86:
            r9.infoIterator = r1
        L88:
            r11 = r2
            goto L12e
        L8b:
            org.bytedeco.javacpp.tools.InfoMap r11 = r9.infoMap
            if (r11 == 0) goto L12d
            boolean r0 = r10.incomplete
            if (r0 != 0) goto L12d
            org.bytedeco.javacpp.tools.Type r0 = r10.type
            if (r0 == 0) goto L12d
            java.lang.String r0 = r0.cppName
            if (r0 == 0) goto L12d
            java.util.ListIterator<org.bytedeco.javacpp.tools.Info> r4 = r9.infoIterator
            if (r4 != 0) goto L12d
            java.util.List r11 = r11.get(r0)
            org.bytedeco.javacpp.tools.InfoMap r0 = r9.infoMap
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "const "
            r4.<init>(r5)
            org.bytedeco.javacpp.tools.Type r5 = r10.type
            java.lang.String r5 = r5.cppName
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            java.util.List r0 = r0.get(r4)
            if (r11 == 0) goto L110
            if (r0 == 0) goto L110
            boolean r4 = r11.equals(r0)
            if (r4 != 0) goto L110
            java.util.Iterator r4 = r11.iterator()
        Lc9:
            boolean r5 = r4.hasNext()
            java.lang.String r6 = " "
            if (r5 == 0) goto Lea
            java.lang.Object r5 = r4.next()
            org.bytedeco.javacpp.tools.Info r5 = (org.bytedeco.javacpp.tools.Info) r5
            java.lang.String[] r5 = r5.pointerTypes
            if (r5 == 0) goto Lc9
            int r7 = r5.length
            if (r7 <= 0) goto Lc9
            r4 = r5[r2]
            int r5 = r4.lastIndexOf(r6)
            int r5 = r5 + r3
            java.lang.String r4 = r4.substring(r5)
            goto Leb
        Lea:
            r4 = r1
        Leb:
            java.util.Iterator r5 = r0.iterator()
        Lef:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L10e
            java.lang.Object r7 = r5.next()
            org.bytedeco.javacpp.tools.Info r7 = (org.bytedeco.javacpp.tools.Info) r7
            java.lang.String[] r7 = r7.pointerTypes
            if (r7 == 0) goto Lef
            int r8 = r7.length
            if (r8 <= 0) goto Lef
            r5 = r7[r2]
            int r6 = r5.lastIndexOf(r6)
            int r6 = r6 + r3
            java.lang.String r5 = r5.substring(r6)
            goto L112
        L10e:
            r5 = r1
            goto L112
        L110:
            r4 = r1
            r5 = r4
        L112:
            if (r5 == 0) goto L12d
            if (r4 == 0) goto L12d
            boolean r4 = r5.equals(r4)
            if (r4 != 0) goto L12d
            r11.addAll(r0)
            int r0 = r11.size()
            if (r0 <= 0) goto L129
            java.util.ListIterator r1 = r11.listIterator()
        L129:
            r9.infoIterator = r1
            goto L88
        L12d:
            r11 = r3
        L12e:
            org.bytedeco.javacpp.tools.InfoMap r0 = r9.infoMap
            if (r0 == 0) goto L17e
            org.bytedeco.javacpp.tools.Declarator r1 = r10.declarator
            if (r1 == 0) goto L17e
            org.bytedeco.javacpp.tools.Type r1 = r1.type
            if (r1 == 0) goto L17e
            java.lang.String r1 = r1.cppName
            org.bytedeco.javacpp.tools.Info r0 = r0.getFirst(r1)
            if (r0 == 0) goto L150
            boolean r1 = r0.skip
            if (r1 == 0) goto L150
            java.lang.String[] r1 = r0.valueTypes
            if (r1 != 0) goto L150
            java.lang.String[] r0 = r0.pointerTypes
            if (r0 != 0) goto L150
        L14e:
            r11 = r2
            goto L17e
        L150:
            org.bytedeco.javacpp.tools.Declarator r0 = r10.declarator
            org.bytedeco.javacpp.tools.Parameters r0 = r0.parameters
            if (r0 == 0) goto L17e
            org.bytedeco.javacpp.tools.Declarator[] r0 = r0.declarators
            int r1 = r0.length
            r4 = r2
        L15a:
            if (r4 >= r1) goto L17e
            r5 = r0[r4]
            if (r5 == 0) goto L17b
            org.bytedeco.javacpp.tools.Type r5 = r5.type
            if (r5 == 0) goto L17b
            org.bytedeco.javacpp.tools.InfoMap r6 = r9.infoMap
            java.lang.String r5 = r5.cppName
            org.bytedeco.javacpp.tools.Info r5 = r6.getFirst(r5)
            if (r5 == 0) goto L17b
            boolean r6 = r5.skip
            if (r6 == 0) goto L17b
            java.lang.String[] r6 = r5.valueTypes
            if (r6 != 0) goto L17b
            java.lang.String[] r5 = r5.pointerTypes
            if (r5 != 0) goto L17b
            goto L14e
        L17b:
            int r4 = r4 + 1
            goto L15a
        L17e:
            org.bytedeco.javacpp.tools.Type r0 = r10.type
            if (r0 == 0) goto L18d
            java.lang.String r0 = r0.javaName
            java.lang.String r1 = "Pointer"
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L18d
            r11 = r2
        L18d:
            if (r11 != 0) goto L190
            return r2
        L190:
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            java.util.ListIterator r0 = r11.listIterator()
            r0.add(r10)
            r0.previous()
        L19f:
            boolean r10 = r0.hasNext()
            if (r10 == 0) goto L1d8
            java.lang.Object r10 = r0.next()
            org.bytedeco.javacpp.tools.Declaration r10 = (org.bytedeco.javacpp.tools.Declaration) r10
            org.bytedeco.javacpp.tools.Declarator r10 = r10.declarator
            if (r10 == 0) goto L1b9
            org.bytedeco.javacpp.tools.Declaration r1 = r10.definition
            if (r1 == 0) goto L1b9
            r0.add(r1)
            r0.previous()
        L1b9:
            if (r10 == 0) goto L19f
            org.bytedeco.javacpp.tools.Parameters r10 = r10.parameters
            if (r10 == 0) goto L19f
            org.bytedeco.javacpp.tools.Declarator[] r10 = r10.declarators
            if (r10 == 0) goto L19f
            int r1 = r10.length
            r4 = r2
        L1c5:
            if (r4 >= r1) goto L19f
            r5 = r10[r4]
            if (r5 == 0) goto L1d5
            org.bytedeco.javacpp.tools.Declaration r5 = r5.definition
            if (r5 == 0) goto L1d5
            r0.add(r5)
            r0.previous()
        L1d5:
            int r4 = r4 + 1
            goto L1c5
        L1d8:
            r10 = r2
        L1d9:
            boolean r0 = r11.isEmpty()
            if (r0 != 0) goto L295
            int r0 = r11.size()
            int r0 = r0 - r3
            java.lang.Object r0 = r11.remove(r0)
            org.bytedeco.javacpp.tools.Declaration r0 = (org.bytedeco.javacpp.tools.Declaration) r0
            org.bytedeco.javacpp.tools.Context r1 = r9.context
            if (r1 == 0) goto L207
            boolean r4 = r1.inaccessible
            if (r4 == 0) goto L204
            boolean r1 = r1.virtualize
            if (r1 == 0) goto L202
            org.bytedeco.javacpp.tools.Declarator r1 = r0.declarator
            if (r1 == 0) goto L202
            org.bytedeco.javacpp.tools.Type r1 = r1.type
            if (r1 == 0) goto L202
            boolean r1 = r1.virtual
            if (r1 != 0) goto L204
        L202:
            r1 = r3
            goto L205
        L204:
            r1 = r2
        L205:
            r0.inaccessible = r1
        L207:
            java.lang.String r1 = r0.text
            int r1 = r1.length()
            if (r1 != 0) goto L211
            r0.inaccessible = r3
        L211:
            java.util.ListIterator r1 = r9.listIterator()
            r4 = r2
        L216:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto L256
            java.lang.Object r5 = r1.next()
            org.bytedeco.javacpp.tools.Declaration r5 = (org.bytedeco.javacpp.tools.Declaration) r5
            if (r5 == 0) goto L216
            java.lang.String r6 = r5.signature
            if (r6 == 0) goto L216
            int r6 = r6.length()
            if (r6 <= 0) goto L216
            java.lang.String r6 = r5.signature
            java.lang.String r7 = r0.signature
            boolean r6 = r6.equals(r7)
            if (r6 == 0) goto L216
            boolean r6 = r5.constMember
            if (r6 == 0) goto L240
            boolean r6 = r0.constMember
            if (r6 == 0) goto L250
        L240:
            boolean r6 = r5.inaccessible
            if (r6 == 0) goto L248
            boolean r6 = r0.inaccessible
            if (r6 == 0) goto L250
        L248:
            boolean r5 = r5.incomplete
            if (r5 == 0) goto L254
            boolean r5 = r0.incomplete
            if (r5 != 0) goto L254
        L250:
            r1.remove()
            goto L216
        L254:
            r4 = r3
            goto L216
        L256:
            org.bytedeco.javacpp.tools.DeclarationList r1 = r9.inherited
            if (r1 == 0) goto L285
            java.util.ListIterator r1 = r1.listIterator()
        L25e:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto L285
            java.lang.Object r5 = r1.next()
            org.bytedeco.javacpp.tools.Declaration r5 = (org.bytedeco.javacpp.tools.Declaration) r5
            java.lang.String r6 = r5.signature
            int r6 = r6.length()
            if (r6 <= 0) goto L25e
            java.lang.String r6 = r5.signature
            java.lang.String r7 = r0.signature
            boolean r6 = r6.equals(r7)
            if (r6 == 0) goto L25e
            boolean r5 = r5.incomplete
            if (r5 != 0) goto L25e
            boolean r5 = r0.incomplete
            if (r5 == 0) goto L25e
            r4 = r3
        L285:
            if (r4 != 0) goto L1d9
            java.lang.String r10 = r0.text
            java.lang.String r10 = r9.rescan(r10)
            r0.text = r10
            super.add(r0)
            r10 = r3
            goto L1d9
        L295:
            return r10
    }

    public java.lang.String rescan(java.lang.String r4) {
            r3 = this;
            java.lang.String r0 = r3.spacing
            if (r0 != 0) goto L5
            return r4
        L5:
            java.util.Scanner r0 = new java.util.Scanner
            r0.<init>(r4)
            java.lang.String r4 = ""
        Lc:
            boolean r1 = r0.hasNextLine()     // Catch: java.lang.Throwable -> L3b
            if (r1 == 0) goto L42
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L3b
            r1.<init>()     // Catch: java.lang.Throwable -> L3b
            r1.append(r4)     // Catch: java.lang.Throwable -> L3b
            java.lang.String r4 = r3.spacing     // Catch: java.lang.Throwable -> L3b
            r1.append(r4)     // Catch: java.lang.Throwable -> L3b
            java.lang.String r4 = r0.nextLine()     // Catch: java.lang.Throwable -> L3b
            r1.append(r4)     // Catch: java.lang.Throwable -> L3b
            java.lang.String r4 = r1.toString()     // Catch: java.lang.Throwable -> L3b
            java.lang.String r1 = r3.spacing     // Catch: java.lang.Throwable -> L3b
            r2 = 10
            int r1 = r1.lastIndexOf(r2)     // Catch: java.lang.Throwable -> L3b
            if (r1 < 0) goto L3d
            java.lang.String r2 = r3.spacing     // Catch: java.lang.Throwable -> L3b
            java.lang.String r1 = r2.substring(r1)     // Catch: java.lang.Throwable -> L3b
            goto L3f
        L3b:
            r3 = move-exception
            goto L46
        L3d:
            java.lang.String r1 = "\n"
        L3f:
            r3.spacing = r1     // Catch: java.lang.Throwable -> L3b
            goto Lc
        L42:
            r0.close()
            return r4
        L46:
            r0.close()     // Catch: java.lang.Throwable -> L4a
            goto L4e
        L4a:
            r4 = move-exception
            r3.addSuppressed(r4)
        L4e:
            throw r3
    }
}
