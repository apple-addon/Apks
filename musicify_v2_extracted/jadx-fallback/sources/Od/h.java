package Od;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class h implements Od.m.a, com.airbnb.epoxy.b0, Pg.a.InterfaceC0161a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f15023a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f15024b;

    public /* synthetic */ h(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            r0.f15023a = r1
            r0.f15024b = r2
            r0.<init>()
            return
    }

    @Override // Od.m.a
    public java.lang.Object apply(java.lang.Object r12) {
            r11 = this;
            r0 = r12
            android.database.sqlite.SQLiteDatabase r0 = (android.database.sqlite.SQLiteDatabase) r0
            java.lang.Object r12 = r11.f15023a
            Od.m r12 = (Od.m) r12
            Od.e r1 = r12.f15041d
            int r2 = r1.c()
            java.lang.Object r11 = r11.f15024b
            Hd.l r11 = (Hd.l) r11
            java.util.ArrayList r8 = r12.l(r0, r11, r2)
            Ed.e[] r2 = Ed.e.values()
            int r3 = r2.length
            r9 = 0
            r4 = r9
        L1c:
            if (r4 >= r3) goto L3f
            r5 = r2[r4]
            Ed.e r6 = r11.f6275c
            if (r5 != r6) goto L25
            goto L3c
        L25:
            int r6 = r1.c()
            int r7 = r8.size()
            int r6 = r6 - r7
            if (r6 > 0) goto L31
            goto L3f
        L31:
            Hd.l r5 = r11.e(r5)
            java.util.ArrayList r5 = r12.l(r0, r5, r6)
            r8.addAll(r5)
        L3c:
            int r4 = r4 + 1
            goto L1c
        L3f:
            java.util.HashMap r11 = new java.util.HashMap
            r11.<init>()
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r1 = "event_id IN ("
            r12.<init>(r1)
            r1 = r9
        L4c:
            int r2 = r8.size()
            r10 = 1
            if (r1 >= r2) goto L6f
            java.lang.Object r2 = r8.get(r1)
            Od.f r2 = (Od.f) r2
            long r2 = r2.b()
            r12.append(r2)
            int r2 = r8.size()
            int r2 = r2 - r10
            if (r1 >= r2) goto L6c
            r2 = 44
            r12.append(r2)
        L6c:
            int r1 = r1 + 1
            goto L4c
        L6f:
            r1 = 41
            r12.append(r1)
            java.lang.String r1 = "value"
            java.lang.String r2 = "event_id"
            java.lang.String r3 = "name"
            java.lang.String[] r2 = new java.lang.String[]{r2, r3, r1}
            java.lang.String r3 = r12.toString()
            r6 = 0
            r7 = 0
            java.lang.String r1 = "event_metadata"
            r4 = 0
            r5 = 0
            android.database.Cursor r12 = r0.query(r1, r2, r3, r4, r5, r6, r7)
        L8c:
            boolean r0 = r12.moveToNext()     // Catch: java.lang.Throwable -> L126
            if (r0 == 0) goto Lc0
            long r0 = r12.getLong(r9)     // Catch: java.lang.Throwable -> L126
            java.lang.Long r2 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Throwable -> L126
            java.lang.Object r2 = r11.get(r2)     // Catch: java.lang.Throwable -> L126
            java.util.Set r2 = (java.util.Set) r2     // Catch: java.lang.Throwable -> L126
            if (r2 != 0) goto Lae
            java.util.HashSet r2 = new java.util.HashSet     // Catch: java.lang.Throwable -> L126
            r2.<init>()     // Catch: java.lang.Throwable -> L126
            java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Throwable -> L126
            r11.put(r0, r2)     // Catch: java.lang.Throwable -> L126
        Lae:
            Od.m$b r0 = new Od.m$b     // Catch: java.lang.Throwable -> L126
            java.lang.String r1 = r12.getString(r10)     // Catch: java.lang.Throwable -> L126
            r3 = 2
            java.lang.String r3 = r12.getString(r3)     // Catch: java.lang.Throwable -> L126
            r0.<init>(r1, r3)     // Catch: java.lang.Throwable -> L126
            r2.add(r0)     // Catch: java.lang.Throwable -> L126
            goto L8c
        Lc0:
            r12.close()
            java.util.ListIterator r12 = r8.listIterator()
        Lc7:
            boolean r0 = r12.hasNext()
            if (r0 == 0) goto L125
            java.lang.Object r0 = r12.next()
            Od.f r0 = (Od.f) r0
            long r1 = r0.b()
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            boolean r1 = r11.containsKey(r1)
            if (r1 != 0) goto Le2
            goto Lc7
        Le2:
            Hd.p r1 = r0.a()
            Hd.j$a r1 = r1.m()
            long r2 = r0.b()
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            java.lang.Object r2 = r11.get(r2)
            java.util.Set r2 = (java.util.Set) r2
            java.util.Iterator r2 = r2.iterator()
        Lfc:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L110
            java.lang.Object r3 = r2.next()
            Od.m$b r3 = (Od.m.b) r3
            java.lang.String r4 = r3.f15043a
            java.lang.String r3 = r3.f15044b
            r1.a(r4, r3)
            goto Lfc
        L110:
            long r2 = r0.b()
            Hd.u r0 = r0.c()
            Hd.j r1 = r1.b()
            Od.b r4 = new Od.b
            r4.<init>(r2, r0, r1)
            r12.set(r4)
            goto Lc7
        L125:
            return r8
        L126:
            r0 = move-exception
            r11 = r0
            r12.close()
            throw r11
    }

    @Override // Pg.a.InterfaceC0161a
    public void d(Pg.b r2) {
            r1 = this;
            java.lang.Object r0 = r1.f15023a
            Pg.a$a r0 = (Pg.a.InterfaceC0161a) r0
            r0.d(r2)
            java.lang.Object r1 = r1.f15024b
            Pg.a$a r1 = (Pg.a.InterfaceC0161a) r1
            r1.d(r2)
            return
    }

    @Override // com.airbnb.epoxy.b0
    public void onModelBound(com.airbnb.epoxy.AbstractC3245w r2, java.lang.Object r3, int r4) {
            r1 = this;
            com.apple.android.music.X r2 = (com.apple.android.music.X) r2
            com.airbnb.epoxy.l$a r3 = (com.airbnb.epoxy.AbstractC3235l.a) r3
            java.lang.Object r0 = r1.f15023a
            com.apple.android.music.data.emoji.db.entities.Emoji r0 = (com.apple.android.music.data.emoji.db.entities.Emoji) r0
            java.lang.Object r1 = r1.f15024b
            com.apple.android.music.common.actionsheet.EmojiKeyboardEpoxyController r1 = (com.apple.android.music.common.actionsheet.EmojiKeyboardEpoxyController) r1
            com.apple.android.music.common.actionsheet.EmojiKeyboardEpoxyController.b(r0, r1, r2, r3, r4)
            return
    }
}
