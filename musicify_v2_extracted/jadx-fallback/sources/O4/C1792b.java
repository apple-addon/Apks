package O4;

/* JADX INFO: renamed from: O4.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@O4.S.b("activity")
@kotlin.Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"LO4/b;", "LO4/S;", "LO4/b$a;", "a", "b", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class C1792b extends O4.S<O4.C1792b.a> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.content.Context f14708c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final android.app.Activity f14709d;

    /* JADX INFO: renamed from: O4.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a extends O4.G {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public android.content.Intent f14710g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public java.lang.String f14711h;

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static java.lang.String u(android.content.Context r1, java.lang.String r2) {
                if (r2 == 0) goto L12
                java.lang.String r1 = r1.getPackageName()
                java.lang.String r0 = "getPackageName(...)"
                kotlin.jvm.internal.l.f(r1, r0)
                java.lang.String r0 = "${applicationId}"
                java.lang.String r1 = Gj.w.B(r2, r0, r1)
                return r1
            L12:
                r1 = 0
                return r1
        }

        @Override // O4.G
        public final boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                r1 = 0
                if (r5 == 0) goto L39
                boolean r2 = r5 instanceof O4.C1792b.a
                if (r2 != 0) goto Lc
                goto L39
            Lc:
                boolean r2 = super.equals(r5)
                if (r2 == 0) goto L39
                android.content.Intent r2 = r4.f14710g
                if (r2 == 0) goto L20
                r3 = r5
                O4.b$a r3 = (O4.C1792b.a) r3
                android.content.Intent r3 = r3.f14710g
                boolean r2 = r2.filterEquals(r3)
                goto L2a
            L20:
                r2 = r5
                O4.b$a r2 = (O4.C1792b.a) r2
                android.content.Intent r2 = r2.f14710g
                if (r2 != 0) goto L29
                r2 = r0
                goto L2a
            L29:
                r2 = r1
            L2a:
                if (r2 == 0) goto L39
                java.lang.String r4 = r4.f14711h
                O4.b$a r5 = (O4.C1792b.a) r5
                java.lang.String r5 = r5.f14711h
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 == 0) goto L39
                return r0
            L39:
                return r1
        }

        @Override // O4.G
        public final int hashCode() {
                r3 = this;
                int r0 = super.hashCode()
                int r0 = r0 * 31
                android.content.Intent r1 = r3.f14710g
                r2 = 0
                if (r1 == 0) goto L10
                int r1 = r1.filterHashCode()
                goto L11
            L10:
                r1 = r2
            L11:
                int r0 = r0 + r1
                int r0 = r0 * 31
                java.lang.String r3 = r3.f14711h
                if (r3 == 0) goto L1c
                int r2 = r3.hashCode()
            L1c:
                int r0 = r0 + r2
                return r0
        }

        @Override // O4.G
        public final void s(android.content.Context r4, android.util.AttributeSet r5) {
                r3 = this;
                super.s(r4, r5)
                android.content.res.Resources r0 = r4.getResources()
                int[] r1 = O4.V.f14704a
                android.content.res.TypedArray r5 = r0.obtainAttributes(r5, r1)
                java.lang.String r0 = "obtainAttributes(...)"
                kotlin.jvm.internal.l.f(r5, r0)
                r0 = 4
                java.lang.String r0 = r5.getString(r0)
                java.lang.String r0 = u(r4, r0)
                android.content.Intent r1 = r3.f14710g
                if (r1 != 0) goto L26
                android.content.Intent r1 = new android.content.Intent
                r1.<init>()
                r3.f14710g = r1
            L26:
                android.content.Intent r1 = r3.f14710g
                kotlin.jvm.internal.l.d(r1)
                r1.setPackage(r0)
                r0 = 0
                java.lang.String r1 = r5.getString(r0)
                if (r1 == 0) goto L68
                char r0 = r1.charAt(r0)
                r2 = 46
                if (r0 != r2) goto L50
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.String r2 = r4.getPackageName()
                r0.append(r2)
                r0.append(r1)
                java.lang.String r1 = r0.toString()
            L50:
                android.content.ComponentName r0 = new android.content.ComponentName
                r0.<init>(r4, r1)
                android.content.Intent r1 = r3.f14710g
                if (r1 != 0) goto L60
                android.content.Intent r1 = new android.content.Intent
                r1.<init>()
                r3.f14710g = r1
            L60:
                android.content.Intent r1 = r3.f14710g
                kotlin.jvm.internal.l.d(r1)
                r1.setComponent(r0)
            L68:
                r0 = 1
                java.lang.String r0 = r5.getString(r0)
                android.content.Intent r1 = r3.f14710g
                if (r1 != 0) goto L78
                android.content.Intent r1 = new android.content.Intent
                r1.<init>()
                r3.f14710g = r1
            L78:
                android.content.Intent r1 = r3.f14710g
                kotlin.jvm.internal.l.d(r1)
                r1.setAction(r0)
                r0 = 2
                java.lang.String r0 = r5.getString(r0)
                java.lang.String r0 = u(r4, r0)
                if (r0 == 0) goto La2
                android.net.Uri r0 = android.net.Uri.parse(r0)
                android.content.Intent r1 = r3.f14710g
                if (r1 != 0) goto L9a
                android.content.Intent r1 = new android.content.Intent
                r1.<init>()
                r3.f14710g = r1
            L9a:
                android.content.Intent r1 = r3.f14710g
                kotlin.jvm.internal.l.d(r1)
                r1.setData(r0)
            La2:
                r0 = 3
                java.lang.String r0 = r5.getString(r0)
                java.lang.String r4 = u(r4, r0)
                r3.f14711h = r4
                r5.recycle()
                return
        }

        @Override // O4.G
        public final java.lang.String toString() {
                r4 = this;
                android.content.Intent r0 = r4.f14710g
                r1 = 0
                if (r0 == 0) goto La
                android.content.ComponentName r0 = r0.getComponent()
                goto Lb
            La:
                r0 = r1
            Lb:
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                java.lang.String r3 = super.toString()
                r2.append(r3)
                if (r0 == 0) goto L26
                java.lang.String r4 = " class="
                r2.append(r4)
                java.lang.String r4 = r0.getClassName()
                r2.append(r4)
                goto L38
            L26:
                android.content.Intent r4 = r4.f14710g
                if (r4 == 0) goto L2e
                java.lang.String r1 = r4.getAction()
            L2e:
                if (r1 == 0) goto L38
                java.lang.String r4 = " action="
                r2.append(r4)
                r2.append(r1)
            L38:
                java.lang.String r4 = r2.toString()
                java.lang.String r0 = "toString(...)"
                kotlin.jvm.internal.l.f(r4, r0)
                return r4
        }
    }

    /* JADX INFO: renamed from: O4.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0147b implements O4.S.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f14712a;

        public C0147b(int r1) {
                r0 = this;
                r0.<init>()
                r0.f14712a = r1
                return
        }
    }

    public C1792b(android.content.Context r3) {
            r2 = this;
            r2.<init>()
            r2.f14708c = r3
            O4.a r0 = new O4.a
            r1 = 0
            r0.<init>(r1)
            Fj.i r3 = Fj.p.x(r0, r3)
            java.util.Iterator r3 = r3.iterator()
        L13:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L25
            java.lang.Object r0 = r3.next()
            r1 = r0
            android.content.Context r1 = (android.content.Context) r1
            boolean r1 = r1 instanceof android.app.Activity
            if (r1 == 0) goto L13
            goto L26
        L25:
            r0 = 0
        L26:
            android.app.Activity r0 = (android.app.Activity) r0
            r2.f14709d = r0
            return
    }

    @Override // O4.S
    public final O4.G a() {
            r1 = this;
            O4.b$a r0 = new O4.b$a
            r0.<init>(r1)
            return r0
    }

    @Override // O4.S
    public final O4.G c(O4.G r10, android.os.Bundle r11, O4.L r12, O4.S.a r13) {
            r9 = this;
            O4.b$a r10 = (O4.C1792b.a) r10
            android.content.Intent r0 = r10.f14710g
            R4.o r1 = r10.f14633b
            if (r0 == 0) goto L16a
            android.content.Intent r0 = new android.content.Intent
            android.content.Intent r2 = r10.f14710g
            r0.<init>(r2)
            r2 = 0
            if (r11 == 0) goto Laa
            r0.putExtras(r11)
            java.lang.String r3 = r10.f14711h
            if (r3 == 0) goto Laa
            int r4 = r3.length()
            if (r4 != 0) goto L21
            goto Laa
        L21:
            java.lang.StringBuffer r4 = new java.lang.StringBuffer
            r4.<init>()
            java.lang.String r5 = "\\{(.+?)\\}"
            java.util.regex.Pattern r5 = java.util.regex.Pattern.compile(r5)
            java.util.regex.Matcher r5 = r5.matcher(r3)
        L30:
            boolean r6 = r5.find()
            if (r6 == 0) goto L9c
            r6 = 1
            java.lang.String r6 = r5.group(r6)
            kotlin.jvm.internal.l.d(r6)
            boolean r7 = r11.containsKey(r6)
            if (r7 == 0) goto L74
            java.lang.String r7 = ""
            r5.appendReplacement(r4, r7)
            java.util.Map r7 = r10.g()
            java.lang.Object r7 = r7.get(r6)
            O4.r r7 = (O4.r) r7
            if (r7 == 0) goto L58
            O4.N<java.lang.Object> r7 = r7.f14716a
            goto L59
        L58:
            r7 = r2
        L59:
            if (r7 == 0) goto L64
            java.lang.Object r6 = r7.a(r6, r11)
            java.lang.String r6 = r7.f(r6)
            goto L70
        L64:
            java.lang.Object r6 = r11.get(r6)
            java.lang.String r6 = java.lang.String.valueOf(r6)
            java.lang.String r6 = android.net.Uri.encode(r6)
        L70:
            r4.append(r6)
            goto L30
        L74:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "Could not find "
            r9.<init>(r10)
            r9.append(r6)
            java.lang.String r10 = " in "
            r9.append(r10)
            r9.append(r11)
            java.lang.String r10 = " to fill data pattern "
            r9.append(r10)
            r9.append(r3)
            java.lang.String r9 = r9.toString()
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r9 = r9.toString()
            r10.<init>(r9)
            throw r10
        L9c:
            r5.appendTail(r4)
            java.lang.String r11 = r4.toString()
            android.net.Uri r11 = android.net.Uri.parse(r11)
            r0.setData(r11)
        Laa:
            boolean r11 = r13 instanceof O4.C1792b.C0147b
            if (r11 == 0) goto Lb6
            r3 = r13
            O4.b$b r3 = (O4.C1792b.C0147b) r3
            int r3 = r3.f14712a
            r0.addFlags(r3)
        Lb6:
            android.app.Activity r3 = r9.f14709d
            if (r3 != 0) goto Lbf
            r4 = 268435456(0x10000000, float:2.524355E-29)
            r0.addFlags(r4)
        Lbf:
            if (r12 == 0) goto Lca
            boolean r4 = r12.f14649a
            if (r4 == 0) goto Lca
            r4 = 536870912(0x20000000, float:1.0842022E-19)
            r0.addFlags(r4)
        Lca:
            java.lang.String r4 = "android-support-navigation:ActivityNavigator:current"
            r5 = 0
            if (r3 == 0) goto Le0
            android.content.Intent r6 = r3.getIntent()
            if (r6 == 0) goto Le0
            int r6 = r6.getIntExtra(r4, r5)
            if (r6 == 0) goto Le0
            java.lang.String r7 = "android-support-navigation:ActivityNavigator:source"
            r0.putExtra(r7, r6)
        Le0:
            int r1 = r1.f16919e
            r0.putExtra(r4, r1)
            android.content.Context r9 = r9.f14708c
            android.content.res.Resources r1 = r9.getResources()
            java.lang.String r4 = "animator"
            if (r12 == 0) goto L123
            int r6 = r12.f14656h
            int r7 = r12.f14657i
            if (r6 <= 0) goto Lff
            java.lang.String r8 = r1.getResourceTypeName(r6)
            boolean r8 = kotlin.jvm.internal.l.c(r8, r4)
            if (r8 != 0) goto L10b
        Lff:
            if (r7 <= 0) goto L115
            java.lang.String r8 = r1.getResourceTypeName(r7)
            boolean r8 = kotlin.jvm.internal.l.c(r8, r4)
            if (r8 == 0) goto L115
        L10b:
            r1.getResourceName(r6)
            r1.getResourceName(r7)
            r10.toString()
            goto L123
        L115:
            java.lang.String r8 = "android-support-navigation:ActivityNavigator:popEnterAnim"
            r0.putExtra(r8, r6)
            java.lang.String r6 = "android-support-navigation:ActivityNavigator:popExitAnim"
            android.content.Intent r6 = r0.putExtra(r6, r7)
            kotlin.jvm.internal.l.d(r6)
        L123:
            if (r11 == 0) goto L12e
            O4.b$b r13 = (O4.C1792b.C0147b) r13
            r13.getClass()
            r9.startActivity(r0)
            goto L131
        L12e:
            r9.startActivity(r0)
        L131:
            if (r12 == 0) goto L169
            if (r3 == 0) goto L169
            int r9 = r12.f14654f
            int r11 = r12.f14655g
            if (r9 <= 0) goto L145
            java.lang.String r12 = r1.getResourceTypeName(r9)
            boolean r12 = kotlin.jvm.internal.l.c(r12, r4)
            if (r12 != 0) goto L151
        L145:
            if (r11 <= 0) goto L15b
            java.lang.String r12 = r1.getResourceTypeName(r11)
            boolean r12 = kotlin.jvm.internal.l.c(r12, r4)
            if (r12 == 0) goto L15b
        L151:
            r1.getResourceName(r9)
            r1.getResourceName(r11)
            r10.toString()
            return r2
        L15b:
            if (r9 >= 0) goto L15f
            if (r11 < 0) goto L169
        L15f:
            if (r9 >= 0) goto L162
            r9 = r5
        L162:
            if (r11 >= 0) goto L165
            goto L166
        L165:
            r5 = r11
        L166:
            r3.overridePendingTransition(r9, r5)
        L169:
            return r2
        L16a:
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = "Destination "
            r9.<init>(r10)
            int r10 = r1.f16919e
            java.lang.String r11 = " does not have an Intent set."
            java.lang.String r9 = G8.m.b(r10, r11, r9)
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r9 = r9.toString()
            r10.<init>(r9)
            throw r10
    }

    @Override // O4.S
    public final boolean j() {
            r0 = this;
            android.app.Activity r0 = r0.f14709d
            if (r0 == 0) goto L9
            r0.finish()
            r0 = 1
            return r0
        L9:
            r0 = 0
            return r0
    }
}
