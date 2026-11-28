package com.apple.android.music.groupings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final com.apple.android.music.groupings.a.C0516a f43278a = null;

    /* JADX INFO: renamed from: com.apple.android.music.groupings.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0516a {
        public static void a(com.apple.android.music.mediaapi.models.MediaEntity r5, X8.n0 r6, androidx.lifecycle.MutableLiveData r7, androidx.lifecycle.MutableLiveData r8, java.lang.String r9, java.lang.String r10) {
                java.lang.String r0 = "filter"
                kotlin.jvm.internal.l.g(r6, r0)
                java.lang.String r0 = "resultNotifier"
                kotlin.jvm.internal.l.g(r7, r0)
                java.lang.String r0 = "tabName"
                kotlin.jvm.internal.l.g(r9, r0)
                java.lang.String r0 = "pageName"
                kotlin.jvm.internal.l.g(r10, r0)
                r0 = 0
                if (r5 == 0) goto L16d
                java.lang.String r1 = r5.getId()
                if (r8 == 0) goto L28
                java.lang.Object r2 = r8.getValue()
                X8.o0 r2 = (X8.o0) r2
                if (r2 == 0) goto L28
                java.lang.String r2 = r2.f26070a
                goto L29
            L28:
                r2 = r0
            L29:
                boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
                if (r1 == 0) goto L6d
                java.lang.String r1 = r5.getUrl()
                if (r1 != 0) goto L39
                java.lang.String r1 = r5.getHref()
            L39:
                if (r8 == 0) goto L46
                java.lang.Object r2 = r8.getValue()
                X8.o0 r2 = (X8.o0) r2
                if (r2 == 0) goto L46
                java.lang.String r2 = r2.f26071b
                goto L47
            L46:
                r2 = r0
            L47:
                boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
                if (r1 == 0) goto L6d
                com.apple.android.music.mediaapi.models.internals.Attributes r1 = r5.getAttributes()
                if (r1 == 0) goto L58
                java.lang.String r1 = r1.getName()
                goto L59
            L58:
                r1 = r0
            L59:
                if (r8 == 0) goto L66
                java.lang.Object r2 = r8.getValue()
                X8.o0 r2 = (X8.o0) r2
                if (r2 == 0) goto L66
                java.lang.String r2 = r2.f26072c
                goto L67
            L66:
                r2 = r0
            L67:
                boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
                if (r1 != 0) goto L91
            L6d:
                if (r8 == 0) goto L91
                X8.o0 r1 = new X8.o0
                java.lang.String r2 = r5.getId()
                java.lang.String r3 = r5.getUrl()
                if (r3 != 0) goto L7f
                java.lang.String r3 = r5.getHref()
            L7f:
                com.apple.android.music.mediaapi.models.internals.Attributes r4 = r5.getAttributes()
                if (r4 == 0) goto L8a
                java.lang.String r4 = r4.getName()
                goto L8b
            L8a:
                r4 = r0
            L8b:
                r1.<init>(r2, r3, r4)
                r8.postValue(r1)
            L91:
                java.util.Map r8 = r5.getRelationships()
                if (r8 == 0) goto L154
                java.lang.String r5 = "tabs"
                java.lang.Object r5 = r8.get(r5)
                com.apple.android.music.mediaapi.models.internals.Relationship r5 = (com.apple.android.music.mediaapi.models.internals.Relationship) r5
                java.lang.String r10 = ") tab. Server response: "
                if (r5 == 0) goto L13d
                com.apple.android.music.mediaapi.models.MediaEntity[] r5 = r5.getEntities()
                if (r5 == 0) goto L13d
                java.lang.Object r5 = p042bi.n.S(r5)
                com.apple.android.music.mediaapi.models.MediaEntity r5 = (com.apple.android.music.mediaapi.models.MediaEntity) r5
                if (r5 == 0) goto L13d
                java.util.Map r5 = r5.getRelationships()
                if (r5 == 0) goto L13d
                java.lang.String r8 = "children"
                java.lang.Object r8 = r5.get(r8)
                com.apple.android.music.mediaapi.models.internals.Relationship r8 = (com.apple.android.music.mediaapi.models.internals.Relationship) r8
                if (r8 == 0) goto L126
                com.apple.android.music.mediaapi.models.MediaEntity[] r8 = r8.getEntities()
                if (r8 == 0) goto L126
                java.util.ArrayList r5 = new java.util.ArrayList
                r5.<init>()
                r6.a(r8)
                int r9 = r8.length
                r10 = 0
            Ld1:
                if (r10 >= r9) goto L115
                r1 = r8[r10]
                boolean r2 = r1 instanceof com.apple.android.music.mediaapi.models.EditorialElement
                if (r2 == 0) goto L102
                r2 = r1
                com.apple.android.music.mediaapi.models.EditorialElement r2 = (com.apple.android.music.mediaapi.models.EditorialElement) r2
                java.lang.String r3 = r2.getKind()
                if (r3 == 0) goto Lfc
                int r3 = java.lang.Integer.parseInt(r3)
                boolean r3 = r6.isValidFcKind(r3)
                if (r3 == 0) goto Lf9
                boolean r2 = r2.shouldExclude()
                if (r2 != 0) goto Lf6
                r5.add(r1)
                goto L112
            Lf6:
                com.apple.android.music.groupings.a$a r1 = com.apple.android.music.groupings.a.f43278a
                goto L112
            Lf9:
                com.apple.android.music.groupings.a$a r1 = com.apple.android.music.groupings.a.f43278a
                goto L112
            Lfc:
                com.apple.android.music.groupings.a$a r1 = com.apple.android.music.groupings.a.f43278a
                r2.getKind()
                goto L112
            L102:
                com.apple.android.music.groupings.a$a r2 = com.apple.android.music.groupings.a.f43278a
                kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
                java.lang.Class<com.apple.android.music.mediaapi.models.EditorialElement> r3 = com.apple.android.music.mediaapi.models.EditorialElement.class
                vi.d r2 = r2.b(r3)
                r2.i()
                java.util.Objects.toString(r1)
            L112:
                int r10 = r10 + 1
                goto Ld1
            L115:
                com.apple.android.music.groupings.a$a r6 = com.apple.android.music.groupings.a.f43278a
                r5.size()
                com.apple.android.music.common.T0 r6 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r8 = com.apple.android.music.common.U0.SUCCESS
                r6.<init>(r8, r5, r0)
                r7.postValue(r6)
                r5 = r0
                goto L183
            L126:
                com.apple.android.music.groupings.a$a r6 = com.apple.android.music.groupings.a.f43278a
                java.lang.StringBuilder r6 = new java.lang.StringBuilder
                java.lang.String r8 = "No child EditorialElements found in the ("
                r6.<init>(r8)
                r6.append(r9)
                r6.append(r10)
                r6.append(r5)
                java.lang.String r5 = r6.toString()
                goto L183
            L13d:
                com.apple.android.music.groupings.a$a r5 = com.apple.android.music.groupings.a.f43278a
                java.lang.StringBuilder r5 = new java.lang.StringBuilder
                java.lang.String r6 = "No relationships found in the ("
                r5.<init>(r6)
                r5.append(r9)
                r5.append(r10)
                r5.append(r8)
                java.lang.String r5 = r5.toString()
                goto L183
            L154:
                com.apple.android.music.groupings.a$a r6 = com.apple.android.music.groupings.a.f43278a
                java.lang.StringBuilder r6 = new java.lang.StringBuilder
                java.lang.String r8 = "No relationships found in "
                r6.<init>(r8)
                r6.append(r10)
                java.lang.String r8 = " - Main grouping. Server response: "
                r6.append(r8)
                r6.append(r5)
                java.lang.String r5 = r6.toString()
                goto L183
            L16d:
                java.lang.StringBuilder r6 = new java.lang.StringBuilder
                java.lang.String r8 = "No root grouping found in "
                r6.<init>(r8)
                r6.append(r10)
                java.lang.String r8 = " response. Server response: "
                r6.append(r8)
                r6.append(r5)
                java.lang.String r5 = r6.toString()
            L183:
                if (r5 == 0) goto L199
                java.lang.Exception r6 = new java.lang.Exception
                r6.<init>(r5)
                com.apple.android.music.groupings.a$a r5 = com.apple.android.music.groupings.a.f43278a
                r6.getMessage()
                com.apple.android.music.common.T0 r5 = new com.apple.android.music.common.T0
                com.apple.android.music.common.U0 r8 = com.apple.android.music.common.U0.FAIL
                r5.<init>(r8, r0, r6)
                r7.postValue(r5)
            L199:
                return
        }

        public static /* synthetic */ void b(com.apple.android.music.groupings.a.C0516a r6, com.apple.android.music.mediaapi.models.MediaEntity r7, X8.n0 r8, androidx.lifecycle.MutableLiveData r9, androidx.lifecycle.MutableLiveData r10, int r11) {
                r11 = r11 & 32
                if (r11 == 0) goto L8
                java.lang.String r11 = "the"
            L6:
                r5 = r11
                goto Lb
            L8:
                java.lang.String r11 = "Grouping"
                goto L6
            Lb:
                r6.getClass()
                java.lang.String r4 = ""
                r0 = r7
                r1 = r8
                r2 = r9
                r3 = r10
                a(r0, r1, r2, r3, r4, r5)
                return
        }
    }

    static {
            com.apple.android.music.groupings.a$a r0 = new com.apple.android.music.groupings.a$a
            r0.<init>()
            com.apple.android.music.groupings.a.f43278a = r0
            return
    }
}
