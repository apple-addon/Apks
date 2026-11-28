package p055c9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f36634a = null;

        static {
                com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType[] r0 = com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType r1 = com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType.TEEN     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType r1 = com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType.CHILD     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                c9.c.a.f36634a = r0
                return
        }
    }

    public static final java.lang.String a(com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember r1, boolean r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = ""
            if (r2 == 0) goto L1d
            java.lang.String r2 = r1.getLastName()
            if (r2 != 0) goto L10
            r2 = r0
        L10:
            java.lang.String r1 = r1.getFirstName()
            if (r1 != 0) goto L17
            goto L18
        L17:
            r0 = r1
        L18:
            java.lang.String r1 = r2.concat(r0)
            return r1
        L1d:
            java.lang.String r2 = r1.getFirstName()
            if (r2 != 0) goto L24
            r2 = r0
        L24:
            java.lang.String r1 = r1.getLastName()
            if (r1 != 0) goto L2b
            goto L2c
        L2b:
            r0 = r1
        L2c:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r2)
            java.lang.String r2 = " "
            r1.append(r2)
            r1.append(r0)
            java.lang.String r1 = r1.toString()
            java.lang.CharSequence r1 = Gj.A.k0(r1)
            java.lang.String r1 = r1.toString()
            return r1
    }

    public static final java.lang.String b(java.lang.String r6) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r6, r0)
            r0 = 3
            char[] r0 = new char[r0]
            r0 = {x0058: FILL_ARRAY_DATA , data: [32, 46, 64} // fill-array
            java.util.List r6 = Gj.A.b0(r6, r0)
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r6 = r6.iterator()
        L1a:
            boolean r1 = r6.hasNext()
            if (r1 == 0) goto L44
            java.lang.Object r1 = r6.next()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Character r1 = Gj.B.o0(r1)
            if (r1 == 0) goto L3d
            char r1 = r1.charValue()
            char r1 = java.lang.Character.toUpperCase(r1)
            java.lang.Character r1 = java.lang.Character.valueOf(r1)
            java.lang.String r1 = r1.toString()
            goto L3e
        L3d:
            r1 = 0
        L3e:
            if (r1 == 0) goto L1a
            r0.add(r1)
            goto L1a
        L44:
            r6 = 2
            java.util.List r6 = p042bi.v.G0(r0, r6)
            r0 = r6
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            r3 = 0
            r4 = 0
            java.lang.String r1 = ""
            r2 = 0
            r5 = 62
            java.lang.String r6 = p042bi.v.j0(r0, r1, r2, r3, r4, r5)
            return r6
    }
}
