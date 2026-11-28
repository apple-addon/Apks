package p507z1;

/* JADX INFO: renamed from: z1.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7018f implements org.xml.sax.ContentHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.xml.sax.ContentHandler f86362a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.text.Editable f86363b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f86364c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public p507z1.C7022j f86365d;

    public C7018f(org.xml.sax.ContentHandler r1, android.text.Editable r2) {
            r0 = this;
            r0.<init>()
            r0.f86362a = r1
            r0.f86363b = r2
            return
    }

    public final void a() {
            r5 = this;
            z1.j r0 = r5.f86365d
            if (r0 == 0) goto L11
            android.text.Editable r1 = r5.f86363b
            int r2 = r1.length()
            r3 = 33
            int r4 = r0.f86378c
            r1.setSpan(r0, r4, r2, r3)
        L11:
            r0 = 0
            r5.f86365d = r0
            return
    }

    @Override // org.xml.sax.ContentHandler
    public final void characters(char[] r1, int r2, int r3) {
            r0 = this;
            org.xml.sax.ContentHandler r0 = r0.f86362a
            r0.characters(r1, r2, r3)
            return
    }

    @Override // org.xml.sax.ContentHandler
    public final void endDocument() {
            r0 = this;
            org.xml.sax.ContentHandler r0 = r0.f86362a
            r0.endDocument()
            return
    }

    @Override // org.xml.sax.ContentHandler
    public final void endElement(java.lang.String r6, java.lang.String r7, java.lang.String r8) {
            r5 = this;
            if (r7 == 0) goto L89
            int r0 = r7.hashCode()
            r1 = -1555043537(0xffffffffa34feb2f, float:-1.12712945E-17)
            if (r0 == r1) goto L35
            r1 = 3453(0xd7d, float:4.839E-42)
            if (r0 == r1) goto L28
            r1 = 3735(0xe97, float:5.234E-42)
            if (r0 == r1) goto L15
            goto L89
        L15:
            java.lang.String r0 = "ul"
            boolean r0 = r7.equals(r0)
            if (r0 != 0) goto L1e
            goto L89
        L1e:
            r5.a()
            int r6 = r5.f86364c
            int r6 = r6 + (-1)
            r5.f86364c = r6
            return
        L28:
            java.lang.String r0 = "li"
            boolean r0 = r7.equals(r0)
            if (r0 != 0) goto L31
            goto L89
        L31:
            r5.a()
            return
        L35:
            java.lang.String r0 = "annotation"
            boolean r0 = r7.equals(r0)
            if (r0 != 0) goto L3e
            goto L89
        L3e:
            android.text.Editable r5 = r5.f86363b
            int r6 = r5.length()
            r7 = 0
            java.lang.Class<z1.g> r8 = p507z1.C7019g.class
            java.lang.Object[] r6 = r5.getSpans(r7, r6, r8)
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            int r0 = r6.length
            r1 = r7
        L52:
            if (r1 >= r0) goto L67
            r2 = r6[r1]
            r3 = r2
            z1.g r3 = (p507z1.C7019g) r3
            int r3 = r5.getSpanFlags(r3)
            r4 = 17
            if (r3 != r4) goto L64
            r8.add(r2)
        L64:
            int r1 = r1 + 1
            goto L52
        L67:
            int r6 = r8.size()
        L6b:
            if (r7 >= r6) goto L88
            java.lang.Object r0 = r8.get(r7)
            z1.g r0 = (p507z1.C7019g) r0
            int r1 = r5.getSpanStart(r0)
            int r2 = r5.length()
            r5.removeSpan(r0)
            if (r1 == r2) goto L85
            r3 = 33
            r5.setSpan(r0, r1, r2, r3)
        L85:
            int r7 = r7 + 1
            goto L6b
        L88:
            return
        L89:
            org.xml.sax.ContentHandler r5 = r5.f86362a
            r5.endElement(r6, r7, r8)
            return
    }

    @Override // org.xml.sax.ContentHandler
    public final void endPrefixMapping(java.lang.String r1) {
            r0 = this;
            org.xml.sax.ContentHandler r0 = r0.f86362a
            r0.endPrefixMapping(r1)
            return
    }

    @Override // org.xml.sax.ContentHandler
    public final void ignorableWhitespace(char[] r1, int r2, int r3) {
            r0 = this;
            org.xml.sax.ContentHandler r0 = r0.f86362a
            r0.ignorableWhitespace(r1, r2, r3)
            return
    }

    @Override // org.xml.sax.ContentHandler
    public final void processingInstruction(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            org.xml.sax.ContentHandler r0 = r0.f86362a
            r0.processingInstruction(r1, r2)
            return
    }

    @Override // org.xml.sax.ContentHandler
    public final void setDocumentLocator(org.xml.sax.Locator r1) {
            r0 = this;
            org.xml.sax.ContentHandler r0 = r0.f86362a
            r0.setDocumentLocator(r1)
            return
    }

    @Override // org.xml.sax.ContentHandler
    public final void skippedEntity(java.lang.String r1) {
            r0 = this;
            org.xml.sax.ContentHandler r0 = r0.f86362a
            r0.skippedEntity(r1)
            return
    }

    @Override // org.xml.sax.ContentHandler
    public final void startDocument() {
            r0 = this;
            org.xml.sax.ContentHandler r0 = r0.f86362a
            r0.startDocument()
            return
    }

    @Override // org.xml.sax.ContentHandler
    public final void startElement(java.lang.String r4, java.lang.String r5, java.lang.String r6, org.xml.sax.Attributes r7) {
            r3 = this;
            if (r5 == 0) goto L87
            int r0 = r5.hashCode()
            android.text.Editable r1 = r3.f86363b
            r2 = -1555043537(0xffffffffa34feb2f, float:-1.12712945E-17)
            if (r0 == r2) goto L46
            r2 = 3453(0xd7d, float:4.839E-42)
            if (r0 == r2) goto L2a
            r1 = 3735(0xe97, float:5.234E-42)
            if (r0 == r1) goto L17
            goto L87
        L17:
            java.lang.String r0 = "ul"
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto L20
            goto L87
        L20:
            r3.a()
            int r4 = r3.f86364c
            int r4 = r4 + 1
            r3.f86364c = r4
            return
        L2a:
            java.lang.String r0 = "li"
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto L33
            goto L87
        L33:
            r3.a()
            z1.j r4 = new z1.j
            z1.i r5 = p507z1.C7021i.f86369h
            int r6 = r3.f86364c
            int r7 = r1.length()
            r4.<init>(r5, r6, r7)
            r3.f86365d = r4
            return
        L46:
            java.lang.String r0 = "annotation"
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto L4f
            goto L87
        L4f:
            if (r7 == 0) goto L86
            int r3 = r7.getLength()
            r4 = 0
        L56:
            if (r4 >= r3) goto L86
            java.lang.String r5 = r7.getLocalName(r4)
            java.lang.String r6 = ""
            if (r5 != 0) goto L61
            r5 = r6
        L61:
            java.lang.String r0 = r7.getValue(r4)
            if (r0 != 0) goto L68
            goto L69
        L68:
            r6 = r0
        L69:
            int r0 = r5.length()
            if (r0 <= 0) goto L83
            int r0 = r6.length()
            if (r0 <= 0) goto L83
            int r0 = r1.length()
            z1.g r2 = new z1.g
            r2.<init>(r5, r6)
            r5 = 17
            r1.setSpan(r2, r0, r0, r5)
        L83:
            int r4 = r4 + 1
            goto L56
        L86:
            return
        L87:
            org.xml.sax.ContentHandler r3 = r3.f86362a
            r3.startElement(r4, r5, r6, r7)
            return
    }

    @Override // org.xml.sax.ContentHandler
    public final void startPrefixMapping(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            org.xml.sax.ContentHandler r0 = r0.f86362a
            r0.startPrefixMapping(r1, r2)
            return
    }
}
