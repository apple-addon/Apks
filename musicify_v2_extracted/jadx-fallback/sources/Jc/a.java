package Jc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class a implements Re.Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f9304a;

    public /* synthetic */ a(int r1) {
            r0 = this;
            r0.f9304a = r1
            r0.<init>()
            return
    }

    public static final androidx.lifecycle.C b(android.view.View r3) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r3, r0)
        L5:
            r0 = 0
            if (r3 == 0) goto L27
            r1 = 2131364703(0x7f0a0b5f, float:1.834925E38)
            java.lang.Object r1 = r3.getTag(r1)
            boolean r2 = r1 instanceof androidx.lifecycle.C
            if (r2 == 0) goto L16
            androidx.lifecycle.C r1 = (androidx.lifecycle.C) r1
            goto L17
        L16:
            r1 = r0
        L17:
            if (r1 == 0) goto L1a
            return r1
        L1a:
            android.view.ViewParent r3 = N5.b0.f(r3)
            boolean r1 = r3 instanceof android.view.View
            if (r1 == 0) goto L25
            android.view.View r3 = (android.view.View) r3
            goto L5
        L25:
            r3 = r0
            goto L5
        L27:
            return r0
    }

    public static void c(android.view.inputmethod.InputConnection r0, android.view.inputmethod.EditorInfo r1, android.widget.TextView r2) {
            if (r0 == 0) goto L20
            java.lang.CharSequence r0 = r1.hintText
            if (r0 != 0) goto L20
            android.view.ViewParent r0 = r2.getParent()
        La:
            boolean r2 = r0 instanceof android.view.View
            if (r2 == 0) goto L20
            boolean r2 = r0 instanceof p330q.e0
            if (r2 == 0) goto L1b
            q.e0 r0 = (p330q.e0) r0
            java.lang.CharSequence r0 = r0.a()
            r1.hintText = r0
            return
        L1b:
            android.view.ViewParent r0 = r0.getParent()
            goto La
        L20:
            return
    }

    public static final java.io.File d(android.content.Context r1, java.lang.String r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = ".preferences_pb"
            java.lang.String r2 = r2.concat(r0)
            java.io.File r1 = J2.a.d(r1, r2)
            return r1
    }

    public static final void e(android.view.View r1, androidx.lifecycle.C r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            r0 = 2131364703(0x7f0a0b5f, float:1.834925E38)
            r1.setTag(r0, r2)
            return
    }

    @Override // Re.Q
    public java.lang.Object a() {
            r2 = this;
            int r2 = r2.f9304a
            switch(r2) {
                case 2: goto L16;
                default: goto L5;
            }
        L5:
            com.google.android.gms.internal.measurement.Z4 r2 = com.google.android.gms.internal.measurement.Z4.f53671b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.Y4 r2 = (com.google.android.gms.internal.measurement.Y4) r2
            boolean r2 = r2.b()
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r2)
            return r2
        L16:
            com.google.android.gms.internal.measurement.I4 r2 = com.google.android.gms.internal.measurement.I4.f53457b
            java.lang.Object r2 = r2.get()
            com.google.android.gms.internal.measurement.L4 r2 = (com.google.android.gms.internal.measurement.L4) r2
            long r0 = r2.m0()
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
            return r2
    }
}
