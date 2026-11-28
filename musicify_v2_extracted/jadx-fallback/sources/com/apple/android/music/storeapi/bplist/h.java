package com.apple.android.music.storeapi.bplist;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static javax.xml.parsers.SAXParserFactory f50570a;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends org.xml.sax.helpers.DefaultHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.util.ArrayDeque f50571a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public java.util.ArrayDeque f50572b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public java.lang.String f50573c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public java.io.Serializable f50574d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public java.lang.StringBuilder f50575e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public com.apple.android.music.storeapi.bplist.a f50576f;

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public final void characters(char[] r2, int r3, int r4) throws org.xml.sax.SAXException {
                r1 = this;
                java.lang.String r0 = new java.lang.String
                r0.<init>(r2, r3, r4)
                java.util.ArrayDeque r2 = r1.f50572b
                java.lang.Object r2 = r2.peek()
                java.lang.String r2 = (java.lang.String) r2
                if (r2 == 0) goto L80
                int r3 = r2.length()
                if (r3 == 0) goto L80
                r3 = -1
                int r4 = r2.hashCode()
                switch(r4) {
                    case -891985903: goto L6c;
                    case 106079: goto L61;
                    case 3076010: goto L56;
                    case 3076014: goto L4b;
                    case 3496350: goto L40;
                    case 3569038: goto L35;
                    case 97196323: goto L2a;
                    case 1958052158: goto L1f;
                    default: goto L1d;
                }
            L1d:
                goto L76
            L1f:
                java.lang.String r4 = "integer"
                boolean r2 = r2.equals(r4)
                if (r2 != 0) goto L28
                goto L76
            L28:
                r3 = 7
                goto L76
            L2a:
                java.lang.String r4 = "false"
                boolean r2 = r2.equals(r4)
                if (r2 != 0) goto L33
                goto L76
            L33:
                r3 = 6
                goto L76
            L35:
                java.lang.String r4 = "true"
                boolean r2 = r2.equals(r4)
                if (r2 != 0) goto L3e
                goto L76
            L3e:
                r3 = 5
                goto L76
            L40:
                java.lang.String r4 = "real"
                boolean r2 = r2.equals(r4)
                if (r2 != 0) goto L49
                goto L76
            L49:
                r3 = 4
                goto L76
            L4b:
                java.lang.String r4 = "date"
                boolean r2 = r2.equals(r4)
                if (r2 != 0) goto L54
                goto L76
            L54:
                r3 = 3
                goto L76
            L56:
                java.lang.String r4 = "data"
                boolean r2 = r2.equals(r4)
                if (r2 != 0) goto L5f
                goto L76
            L5f:
                r3 = 2
                goto L76
            L61:
                java.lang.String r4 = "key"
                boolean r2 = r2.equals(r4)
                if (r2 != 0) goto L6a
                goto L76
            L6a:
                r3 = 1
                goto L76
            L6c:
                java.lang.String r4 = "string"
                boolean r2 = r2.equals(r4)
                if (r2 != 0) goto L75
                goto L76
            L75:
                r3 = 0
            L76:
                switch(r3) {
                    case 0: goto L7a;
                    case 1: goto L7a;
                    case 2: goto L7a;
                    case 3: goto L7a;
                    case 4: goto L7a;
                    case 5: goto L7a;
                    case 6: goto L7a;
                    case 7: goto L7a;
                    default: goto L79;
                }
            L79:
                return
            L7a:
                java.lang.StringBuilder r1 = r1.f50575e
                r1.append(r0)
                return
            L80:
                org.xml.sax.SAXException r1 = new org.xml.sax.SAXException
                java.lang.String r3 = "Invalid tag="
                java.lang.String r2 = A.b.e(r3, r2)
                r1.<init>(r2)
                throw r1
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public final void endDocument() throws org.xml.sax.SAXException {
                r1 = this;
                java.util.ArrayDeque r0 = r1.f50571a
                boolean r0 = r0.isEmpty()
                if (r0 == 0) goto L11
                java.util.ArrayDeque r1 = r1.f50572b
                boolean r1 = r1.isEmpty()
                if (r1 == 0) goto L11
                return
            L11:
                org.xml.sax.SAXException r1 = new org.xml.sax.SAXException
                java.lang.String r0 = "End Of Document while parsing!"
                r1.<init>(r0)
                throw r1
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public final void endElement(java.lang.String r5, java.lang.String r6, java.lang.String r7) throws org.xml.sax.SAXException {
                r4 = this;
                java.lang.String r5 = "Invalid qName="
                if (r7 == 0) goto L1e0
                int r6 = r7.length()
                if (r6 == 0) goto L1e0
                java.util.ArrayDeque r6 = r4.f50572b
                java.lang.Object r6 = r6.pop()
                java.lang.String r6 = (java.lang.String) r6
                boolean r0 = r7.equals(r6)
                if (r0 == 0) goto L1d2
                r6 = 0
                int r0 = r7.hashCode()     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
                r1 = 1
                r2 = 0
                switch(r0) {
                    case -891985903: goto L92;
                    case 106079: goto L88;
                    case 3076010: goto L7e;
                    case 3076014: goto L73;
                    case 3083190: goto L69;
                    case 3496350: goto L5e;
                    case 3569038: goto L54;
                    case 93090393: goto L4a;
                    case 97196323: goto L40;
                    case 106756366: goto L36;
                    case 1958052158: goto L24;
                    default: goto L22;
                }     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
            L22:
                goto L9c
            L24:
                java.lang.String r0 = "integer"
                boolean r0 = r7.equals(r0)     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
                if (r0 == 0) goto L9c
                r0 = 9
                goto L9d
            L30:
                r5 = move-exception
                goto L1cf
            L33:
                r5 = move-exception
                goto L1c7
            L36:
                java.lang.String r0 = "plist"
                boolean r0 = r7.equals(r0)     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
                if (r0 == 0) goto L9c
                r0 = r2
                goto L9d
            L40:
                java.lang.String r0 = "false"
                boolean r0 = r7.equals(r0)     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
                if (r0 == 0) goto L9c
                r0 = 4
                goto L9d
            L4a:
                java.lang.String r0 = "array"
                boolean r0 = r7.equals(r0)     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
                if (r0 == 0) goto L9c
                r0 = r1
                goto L9d
            L54:
                java.lang.String r0 = "true"
                boolean r0 = r7.equals(r0)     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
                if (r0 == 0) goto L9c
                r0 = 3
                goto L9d
            L5e:
                java.lang.String r0 = "real"
                boolean r0 = r7.equals(r0)     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
                if (r0 == 0) goto L9c
                r0 = 10
                goto L9d
            L69:
                java.lang.String r0 = "dict"
                boolean r0 = r7.equals(r0)     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
                if (r0 == 0) goto L9c
                r0 = 2
                goto L9d
            L73:
                java.lang.String r0 = "date"
                boolean r0 = r7.equals(r0)     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
                if (r0 == 0) goto L9c
                r0 = 8
                goto L9d
            L7e:
                java.lang.String r0 = "data"
                boolean r0 = r7.equals(r0)     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
                if (r0 == 0) goto L9c
                r0 = 7
                goto L9d
            L88:
                java.lang.String r0 = "key"
                boolean r0 = r7.equals(r0)     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
                if (r0 == 0) goto L9c
                r0 = 6
                goto L9d
            L92:
                java.lang.String r0 = "string"
                boolean r0 = r7.equals(r0)     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
                if (r0 == 0) goto L9c
                r0 = 5
                goto L9d
            L9c:
                r0 = -1
            L9d:
                java.util.ArrayDeque r3 = r4.f50571a
                switch(r0) {
                    case 0: goto L167;
                    case 1: goto L167;
                    case 2: goto L167;
                    case 3: goto L162;
                    case 4: goto L15d;
                    case 5: goto L154;
                    case 6: goto L14b;
                    case 7: goto L125;
                    case 8: goto L116;
                    case 9: goto L109;
                    case 10: goto Lac;
                    default: goto La2;
                }
            La2:
                org.xml.sax.SAXException r0 = new org.xml.sax.SAXException     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
                java.lang.String r5 = r5.concat(r7)     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
                r0.<init>(r5)     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
                throw r0     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
            Lac:
                java.lang.StringBuilder r5 = r4.f50575e     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
                java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
                java.lang.String r7 = "nan"
                boolean r7 = r5.equalsIgnoreCase(r7)     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
                if (r7 == 0) goto Lc4
                r0 = 9221120237041090560(0x7ff8000000000000, double:NaN)
                java.lang.Double r5 = java.lang.Double.valueOf(r0)     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
                r4.f50574d = r5     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
                goto L16a
            Lc4:
                java.lang.String r7 = "+infinity"
                boolean r7 = r5.equalsIgnoreCase(r7)     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
                if (r7 != 0) goto L100
                java.lang.String r7 = "+inf"
                boolean r7 = r5.equalsIgnoreCase(r7)     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
                if (r7 != 0) goto L100
                java.lang.String r7 = "infinity"
                boolean r7 = r5.equalsIgnoreCase(r7)     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
                if (r7 == 0) goto Ldd
                goto L100
            Ldd:
                java.lang.String r7 = "-infinity"
                boolean r7 = r5.equalsIgnoreCase(r7)     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
                if (r7 != 0) goto Lf6
                java.lang.String r7 = "-inf"
                boolean r7 = r5.equalsIgnoreCase(r7)     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
                if (r7 == 0) goto Lee
                goto Lf6
            Lee:
                java.lang.Double r5 = java.lang.Double.valueOf(r5)     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
                r4.f50574d = r5     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
                goto L16a
            Lf6:
                r0 = -4503599627370496(0xfff0000000000000, double:-Infinity)
                java.lang.Double r5 = java.lang.Double.valueOf(r0)     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
                r4.f50574d = r5     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
                goto L16a
            L100:
                r0 = 9218868437227405312(0x7ff0000000000000, double:Infinity)
                java.lang.Double r5 = java.lang.Double.valueOf(r0)     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
                r4.f50574d = r5     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
                goto L16a
            L109:
                java.lang.StringBuilder r5 = r4.f50575e     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
                java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
                java.lang.Long r5 = java.lang.Long.valueOf(r5)     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
                r4.f50574d = r5     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
                goto L16a
            L116:
                java.text.SimpleDateFormat r5 = com.apple.android.music.storeapi.bplist.g.f50569a     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
                java.lang.StringBuilder r7 = r4.f50575e     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
                java.lang.String r7 = r7.toString()     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
                java.util.Date r5 = r5.parse(r7)     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
                r4.f50574d = r5     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
                goto L16a
            L125:
                java.lang.StringBuilder r5 = r4.f50575e     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
                java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
                java.lang.String r7 = "\\s+"
                java.lang.String r0 = ""
                java.lang.String r5 = r5.replaceAll(r7, r0)     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
                int r7 = r5.length()     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
                if (r7 >= r1) goto L13e
                byte[] r5 = new byte[r2]     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
                r4.f50574d = r5     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
                goto L16a
            L13e:
                java.lang.String r7 = "US-ASCII"
                byte[] r5 = r5.getBytes(r7)     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
                byte[] r5 = com.apple.android.music.storeapi.bplist.e.a(r5)     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
                r4.f50574d = r5     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
                goto L16a
            L14b:
                java.lang.StringBuilder r5 = r4.f50575e     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
                java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
                r4.f50573c = r5     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
                goto L16a
            L154:
                java.lang.StringBuilder r5 = r4.f50575e     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
                java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
                r4.f50574d = r5     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
                goto L16a
            L15d:
                java.lang.Boolean r5 = java.lang.Boolean.FALSE     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
                r4.f50574d = r5     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
                goto L16a
            L162:
                java.lang.Boolean r5 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
                r4.f50574d = r5     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
                goto L16a
            L167:
                r3.pop()     // Catch: java.lang.Throwable -> L30 java.lang.Exception -> L33
            L16a:
                r4.f50575e = r6
                java.lang.String r5 = r4.f50573c
                if (r5 == 0) goto L196
                java.io.Serializable r7 = r4.f50574d
                if (r7 == 0) goto L196
                java.lang.Object r5 = r3.peek()
                boolean r7 = r5 instanceof java.util.Map
                if (r7 == 0) goto L18a
                java.util.Map r5 = (java.util.Map) r5
                java.lang.String r7 = r4.f50573c
                java.io.Serializable r0 = r4.f50574d
                r5.put(r7, r0)
                r4.f50573c = r6
                r4.f50574d = r6
                return
            L18a:
                org.xml.sax.SAXException r4 = new org.xml.sax.SAXException
                java.lang.String r6 = "Invalid hierarchy - key value pair found for non dictionary container="
                java.lang.String r5 = G4.A.b(r5, r6)
                r4.<init>(r5)
                throw r4
            L196:
                if (r5 != 0) goto L1c6
                java.io.Serializable r5 = r4.f50574d
                if (r5 == 0) goto L1c6
                java.lang.Object r5 = r3.peek()
                boolean r7 = r5 instanceof com.apple.android.music.storeapi.bplist.a
                if (r7 == 0) goto L1ac
                com.apple.android.music.storeapi.bplist.a r5 = (com.apple.android.music.storeapi.bplist.a) r5
                java.io.Serializable r7 = r4.f50574d
                r5.a(r7)
                goto L1b7
            L1ac:
                boolean r7 = r5 instanceof java.util.List
                if (r7 == 0) goto L1ba
                java.util.List r5 = (java.util.List) r5
                java.io.Serializable r7 = r4.f50574d
                r5.add(r7)
            L1b7:
                r4.f50574d = r6
                return
            L1ba:
                org.xml.sax.SAXException r4 = new org.xml.sax.SAXException
                java.lang.String r6 = "Invalid hierarchy - key is missing for dictionary container="
                java.lang.String r5 = G4.A.b(r5, r6)
                r4.<init>(r5)
                throw r4
            L1c6:
                return
            L1c7:
                org.xml.sax.SAXException r7 = new org.xml.sax.SAXException     // Catch: java.lang.Throwable -> L30
                java.lang.String r0 = "Parse Error"
                r7.<init>(r0, r5)     // Catch: java.lang.Throwable -> L30
                throw r7     // Catch: java.lang.Throwable -> L30
            L1cf:
                r4.f50575e = r6
                throw r5
            L1d2:
                org.xml.sax.SAXException r4 = new org.xml.sax.SAXException
                java.lang.String r5 = "tag mismatch open="
                java.lang.String r0 = ", close="
                java.lang.String r5 = J4.C1480w1.d(r5, r6, r0, r7)
                r4.<init>(r5)
                throw r4
            L1e0:
                org.xml.sax.SAXException r4 = new org.xml.sax.SAXException
                java.lang.String r5 = A.b.e(r5, r7)
                r4.<init>(r5)
                throw r4
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public final void startDocument() throws org.xml.sax.SAXException {
                r0 = this;
                return
        }

        @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
        public final void startElement(java.lang.String r4, java.lang.String r5, java.lang.String r6, org.xml.sax.Attributes r7) throws org.xml.sax.SAXException {
                r3 = this;
                java.lang.String r4 = "Invalid qName="
                if (r6 == 0) goto L12b
                int r5 = r6.length()
                if (r5 == 0) goto L12b
                java.util.ArrayDeque r5 = r3.f50572b
                r5.push(r6)
                java.util.ArrayDeque r5 = r3.f50571a
                java.lang.String r7 = "Invalid hierarchy"
                r0 = 0
                r1 = -1
                int r2 = r6.hashCode()
                switch(r2) {
                    case -891985903: goto L95;
                    case 106079: goto L8a;
                    case 3076010: goto L7f;
                    case 3076014: goto L74;
                    case 3083190: goto L69;
                    case 3496350: goto L5e;
                    case 3569038: goto L53;
                    case 93090393: goto L48;
                    case 97196323: goto L3a;
                    case 106756366: goto L2c;
                    case 1958052158: goto L1e;
                    default: goto L1c;
                }
            L1c:
                goto L9f
            L1e:
                java.lang.String r2 = "integer"
                boolean r2 = r6.equals(r2)
                if (r2 != 0) goto L28
                goto L9f
            L28:
                r1 = 10
                goto L9f
            L2c:
                java.lang.String r2 = "plist"
                boolean r2 = r6.equals(r2)
                if (r2 != 0) goto L36
                goto L9f
            L36:
                r1 = 9
                goto L9f
            L3a:
                java.lang.String r2 = "false"
                boolean r2 = r6.equals(r2)
                if (r2 != 0) goto L44
                goto L9f
            L44:
                r1 = 8
                goto L9f
            L48:
                java.lang.String r2 = "array"
                boolean r2 = r6.equals(r2)
                if (r2 != 0) goto L51
                goto L9f
            L51:
                r1 = 7
                goto L9f
            L53:
                java.lang.String r2 = "true"
                boolean r2 = r6.equals(r2)
                if (r2 != 0) goto L5c
                goto L9f
            L5c:
                r1 = 6
                goto L9f
            L5e:
                java.lang.String r2 = "real"
                boolean r2 = r6.equals(r2)
                if (r2 != 0) goto L67
                goto L9f
            L67:
                r1 = 5
                goto L9f
            L69:
                java.lang.String r2 = "dict"
                boolean r2 = r6.equals(r2)
                if (r2 != 0) goto L72
                goto L9f
            L72:
                r1 = 4
                goto L9f
            L74:
                java.lang.String r2 = "date"
                boolean r2 = r6.equals(r2)
                if (r2 != 0) goto L7d
                goto L9f
            L7d:
                r1 = 3
                goto L9f
            L7f:
                java.lang.String r2 = "data"
                boolean r2 = r6.equals(r2)
                if (r2 != 0) goto L88
                goto L9f
            L88:
                r1 = 2
                goto L9f
            L8a:
                java.lang.String r2 = "key"
                boolean r2 = r6.equals(r2)
                if (r2 != 0) goto L93
                goto L9f
            L93:
                r1 = 1
                goto L9f
            L95:
                java.lang.String r2 = "string"
                boolean r2 = r6.equals(r2)
                if (r2 != 0) goto L9e
                goto L9f
            L9e:
                r1 = 0
            L9f:
                switch(r1) {
                    case 0: goto L123;
                    case 1: goto L123;
                    case 2: goto L123;
                    case 3: goto L123;
                    case 4: goto Led;
                    case 5: goto L123;
                    case 6: goto L123;
                    case 7: goto Lb7;
                    case 8: goto L123;
                    case 9: goto Lac;
                    case 10: goto L123;
                    default: goto La2;
                }
            La2:
                org.xml.sax.SAXException r3 = new org.xml.sax.SAXException
                java.lang.String r4 = r4.concat(r6)
                r3.<init>(r4)
                throw r3
            Lac:
                com.apple.android.music.storeapi.bplist.a r4 = new com.apple.android.music.storeapi.bplist.a
                r4.<init>()
                r3.f50576f = r4
                r5.push(r4)
                return
            Lb7:
                java.util.ArrayList r4 = new java.util.ArrayList
                r4.<init>()
                java.lang.Object r6 = r5.peek()
                boolean r1 = r6 instanceof com.apple.android.music.storeapi.bplist.a
                if (r1 == 0) goto Lca
                com.apple.android.music.storeapi.bplist.a r6 = (com.apple.android.music.storeapi.bplist.a) r6
                r6.a(r4)
                goto Le3
            Lca:
                boolean r1 = r6 instanceof java.util.List
                if (r1 == 0) goto Ld4
                java.util.List r6 = (java.util.List) r6
                r6.add(r4)
                goto Le3
            Ld4:
                boolean r1 = r6 instanceof java.util.Map
                if (r1 == 0) goto Le7
                java.lang.String r1 = r3.f50573c
                if (r1 == 0) goto Le7
                java.util.Map r6 = (java.util.Map) r6
                r6.put(r1, r4)
                r3.f50573c = r0
            Le3:
                r5.push(r4)
                return
            Le7:
                org.xml.sax.SAXException r3 = new org.xml.sax.SAXException
                r3.<init>(r7)
                throw r3
            Led:
                java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
                r4.<init>()
                java.lang.Object r6 = r5.peek()
                boolean r1 = r6 instanceof com.apple.android.music.storeapi.bplist.a
                if (r1 == 0) goto L100
                com.apple.android.music.storeapi.bplist.a r6 = (com.apple.android.music.storeapi.bplist.a) r6
                r6.a(r4)
                goto L119
            L100:
                boolean r1 = r6 instanceof java.util.List
                if (r1 == 0) goto L10a
                java.util.List r6 = (java.util.List) r6
                r6.add(r4)
                goto L119
            L10a:
                boolean r1 = r6 instanceof java.util.Map
                if (r1 == 0) goto L11d
                java.lang.String r1 = r3.f50573c
                if (r1 == 0) goto L11d
                java.util.Map r6 = (java.util.Map) r6
                r6.put(r1, r4)
                r3.f50573c = r0
            L119:
                r5.push(r4)
                return
            L11d:
                org.xml.sax.SAXException r3 = new org.xml.sax.SAXException
                r3.<init>(r7)
                throw r3
            L123:
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                r4.<init>()
                r3.f50575e = r4
                return
            L12b:
                org.xml.sax.SAXException r3 = new org.xml.sax.SAXException
                java.lang.String r4 = A.b.e(r4, r6)
                r3.<init>(r4)
                throw r3
        }
    }

    static {
            java.lang.String r0 = "XmlPlistParser"
            java.util.logging.Logger.getLogger(r0)
            return
    }

    public static com.apple.android.music.storeapi.bplist.a a(java.io.InputStream r3) throws javax.xml.parsers.ParserConfigurationException, org.xml.sax.SAXException, java.io.IOException {
            javax.xml.parsers.SAXParserFactory r0 = com.apple.android.music.storeapi.bplist.h.f50570a
            if (r0 != 0) goto La
            javax.xml.parsers.SAXParserFactory r0 = javax.xml.parsers.SAXParserFactory.newInstance()
            com.apple.android.music.storeapi.bplist.h.f50570a = r0
        La:
            javax.xml.parsers.SAXParserFactory r0 = com.apple.android.music.storeapi.bplist.h.f50570a
            javax.xml.parsers.SAXParser r0 = r0.newSAXParser()
            com.apple.android.music.storeapi.bplist.h$a r1 = new com.apple.android.music.storeapi.bplist.h$a
            r1.<init>()
            java.util.ArrayDeque r2 = new java.util.ArrayDeque
            r2.<init>()
            r1.f50571a = r2
            java.util.ArrayDeque r2 = new java.util.ArrayDeque
            r2.<init>()
            r1.f50572b = r2
            r2 = 0
            r1.f50573c = r2
            r1.f50574d = r2
            r1.f50575e = r2
            r1.f50576f = r2
            r0.parse(r3, r1)
            com.apple.android.music.storeapi.bplist.a r3 = r1.f50576f
            return r3
    }
}
