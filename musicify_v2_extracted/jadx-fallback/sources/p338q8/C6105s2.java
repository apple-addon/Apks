package p338q8;

/* JADX INFO: renamed from: q8.s2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@java.lang.Deprecated
public final class C6105s2 extends p338q8.G0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f73415b = 0;

    public static java.lang.String H(android.content.Context r3, com.apple.android.music.model.CollectionItemView r4) {
            if (r4 == 0) goto La9
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r4.getTitle()
            r0.append(r1)
            java.lang.String r1 = " "
            r0.append(r1)
            java.lang.String r2 = r4.getSubTitle()
            r0.append(r2)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            int r4 = r4.getContentType()
            r1 = 1
            if (r4 == r1) goto L96
            r1 = 2
            if (r4 == r1) goto L83
            r1 = 3
            if (r4 == r1) goto L70
            r1 = 4
            if (r4 == r1) goto L5d
            r1 = 9
            if (r4 == r1) goto L4a
            r1 = 14
            if (r4 == r1) goto L83
            r1 = 24
            if (r4 == r1) goto L42
            r1 = 42
            if (r4 == r1) goto L96
            goto La9
        L42:
            r4 = 2132018607(0x7f1405af, float:1.9675525E38)
            java.lang.String r3 = r3.getString(r4)
            return r3
        L4a:
            java.lang.StringBuilder r4 = G3.f.c(r0)
            r0 = 2132019920(0x7f140ad0, float:1.9678189E38)
            java.lang.String r3 = r3.getString(r0)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            return r3
        L5d:
            java.lang.StringBuilder r4 = G3.f.c(r0)
            r0 = 2132019182(0x7f1407ee, float:1.9676692E38)
            java.lang.String r3 = r3.getString(r0)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            return r3
        L70:
            java.lang.StringBuilder r4 = G3.f.c(r0)
            r0 = 2132017547(0x7f14018b, float:1.9673375E38)
            java.lang.String r3 = r3.getString(r0)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            return r3
        L83:
            java.lang.StringBuilder r4 = G3.f.c(r0)
            r0 = 2132020172(0x7f140bcc, float:1.96787E38)
            java.lang.String r3 = r3.getString(r0)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            return r3
        L96:
            java.lang.StringBuilder r4 = G3.f.c(r0)
            r0 = 2132019891(0x7f140ab3, float:1.967813E38)
            java.lang.String r3 = r3.getString(r0)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            return r3
        La9:
            java.lang.String r3 = ""
            return r3
    }
}
