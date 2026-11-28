package androidx.fragment.app;

/* JADX INFO: renamed from: androidx.fragment.app.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class LayoutInflaterFactory2C2877z implements android.view.LayoutInflater.Factory2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.fragment.app.G f31163a;

    /* JADX INFO: renamed from: androidx.fragment.app.z$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.view.View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ androidx.fragment.app.O f31164a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ androidx.fragment.app.LayoutInflaterFactory2C2877z f31165b;

        public a(androidx.fragment.app.LayoutInflaterFactory2C2877z r1, androidx.fragment.app.O r2) {
                r0 = this;
                r0.<init>()
                r0.f31165b = r1
                r0.f31164a = r2
                return
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(android.view.View r1) {
                r0 = this;
                androidx.fragment.app.O r1 = r0.f31164a
                r1.i()
                androidx.fragment.app.o r1 = r1.f30964c
                android.view.View r1 = r1.mView
                android.view.ViewParent r1 = r1.getParent()
                android.view.ViewGroup r1 = (android.view.ViewGroup) r1
                androidx.fragment.app.z r0 = r0.f31165b
                androidx.fragment.app.G r0 = r0.f31163a
                androidx.fragment.app.d0 r0 = androidx.fragment.app.d0.f(r1, r0)
                r0.e()
                return
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(android.view.View r1) {
                r0 = this;
                return
        }
    }

    public LayoutInflaterFactory2C2877z(androidx.fragment.app.G r1) {
            r0 = this;
            r0.<init>()
            r0.f31163a = r1
            return
    }

    @Override // android.view.LayoutInflater.Factory2
    public final android.view.View onCreateView(android.view.View r11, java.lang.String r12, android.content.Context r13, android.util.AttributeSet r14) {
            r10 = this;
            java.lang.Class<androidx.fragment.app.FragmentContainerView> r0 = androidx.fragment.app.FragmentContainerView.class
            java.lang.String r0 = r0.getName()
            boolean r0 = r0.equals(r12)
            androidx.fragment.app.G r1 = r10.f31163a
            if (r0 == 0) goto L14
            androidx.fragment.app.FragmentContainerView r10 = new androidx.fragment.app.FragmentContainerView
            r10.<init>(r13, r14, r1)
            return r10
        L14:
            java.lang.String r0 = "fragment"
            boolean r12 = r0.equals(r12)
            r0 = 0
            if (r12 != 0) goto L1f
            goto L194
        L1f:
            java.lang.String r12 = "class"
            java.lang.String r12 = r14.getAttributeValue(r0, r12)
            int[] r2 = V2.a.f23368a
            android.content.res.TypedArray r2 = r13.obtainStyledAttributes(r14, r2)
            r3 = 0
            if (r12 != 0) goto L32
            java.lang.String r12 = r2.getString(r3)
        L32:
            r4 = 1
            r5 = -1
            int r6 = r2.getResourceId(r4, r5)
            r7 = 2
            java.lang.String r8 = r2.getString(r7)
            r2.recycle()
            if (r12 == 0) goto L194
            java.lang.ClassLoader r2 = r13.getClassLoader()
            java.lang.Class r2 = androidx.fragment.app.C2875x.b(r2, r12)     // Catch: java.lang.ClassNotFoundException -> L51
            java.lang.Class<androidx.fragment.app.o> r9 = androidx.fragment.app.ComponentCallbacksC2867o.class
            boolean r2 = r9.isAssignableFrom(r2)     // Catch: java.lang.ClassNotFoundException -> L51
            goto L52
        L51:
            r2 = r3
        L52:
            if (r2 != 0) goto L56
            goto L194
        L56:
            if (r11 == 0) goto L5c
            int r3 = r11.getId()
        L5c:
            if (r3 != r5) goto L81
            if (r6 != r5) goto L81
            if (r8 == 0) goto L63
            goto L81
        L63:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r13 = r14.getPositionDescription()
            r11.append(r13)
            java.lang.String r13 = ": Must specify unique android:id, android:tag, or have a parent with an id for "
            r11.append(r13)
            r11.append(r12)
            java.lang.String r11 = r11.toString()
            r10.<init>(r11)
            throw r10
        L81:
            if (r6 == r5) goto L87
            androidx.fragment.app.o r0 = r1.D(r6)
        L87:
            if (r0 != 0) goto L8f
            if (r8 == 0) goto L8f
            androidx.fragment.app.o r0 = r1.E(r8)
        L8f:
            if (r0 != 0) goto L97
            if (r3 == r5) goto L97
            androidx.fragment.app.o r0 = r1.D(r3)
        L97:
            if (r0 != 0) goto Ld1
            androidx.fragment.app.x r0 = r1.K()
            r13.getClassLoader()
            androidx.fragment.app.o r0 = r0.a(r12)
            r0.mFromLayout = r4
            if (r6 == 0) goto Laa
            r13 = r6
            goto Lab
        Laa:
            r13 = r3
        Lab:
            r0.mFragmentId = r13
            r0.mContainerId = r3
            r0.mTag = r8
            r0.mInLayout = r4
            r0.mFragmentManager = r1
            androidx.fragment.app.y<?> r13 = r1.f30901v
            r0.mHost = r13
            androidx.fragment.app.t r13 = r13.f31160b
            android.os.Bundle r2 = r0.mSavedFragmentState
            r0.onInflate(r13, r14, r2)
            androidx.fragment.app.O r13 = r1.a(r0)
            boolean r14 = androidx.fragment.app.G.M(r7)
            if (r14 == 0) goto Lf4
            r0.toString()
            java.lang.Integer.toHexString(r6)
            goto Lf4
        Ld1:
            boolean r13 = r0.mInLayout
            if (r13 != 0) goto L156
            r0.mInLayout = r4
            r0.mFragmentManager = r1
            androidx.fragment.app.y<?> r13 = r1.f30901v
            r0.mHost = r13
            androidx.fragment.app.t r13 = r13.f31160b
            android.os.Bundle r2 = r0.mSavedFragmentState
            r0.onInflate(r13, r14, r2)
            androidx.fragment.app.O r13 = r1.g(r0)
            boolean r14 = androidx.fragment.app.G.M(r7)
            if (r14 == 0) goto Lf4
            r0.toString()
            java.lang.Integer.toHexString(r6)
        Lf4:
            android.view.ViewGroup r11 = (android.view.ViewGroup) r11
            W2.b$b r14 = W2.b.f24733a
            W2.c r14 = new W2.c
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Attempting to use <fragment> tag to add fragment "
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r2 = " to container "
            r1.append(r2)
            r1.append(r11)
            java.lang.String r1 = r1.toString()
            r14.<init>(r0, r1)
            W2.b.b(r14)
            W2.b$b r14 = W2.b.a(r0)
            r14.getClass()
            r0.mContainer = r11
            r13.i()
            r13.h()
            android.view.View r11 = r0.mView
            if (r11 == 0) goto L148
            if (r6 == 0) goto L12e
            r11.setId(r6)
        L12e:
            android.view.View r11 = r0.mView
            java.lang.Object r11 = r11.getTag()
            if (r11 != 0) goto L13b
            android.view.View r11 = r0.mView
            r11.setTag(r8)
        L13b:
            android.view.View r11 = r0.mView
            androidx.fragment.app.z$a r12 = new androidx.fragment.app.z$a
            r12.<init>(r10, r13)
            r11.addOnAttachStateChangeListener(r12)
            android.view.View r10 = r0.mView
            return r10
        L148:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "Fragment "
            java.lang.String r13 = " did not create a view."
            java.lang.String r11 = F9.j.c(r11, r12, r13)
            r10.<init>(r11)
            throw r10
        L156:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r13 = r14.getPositionDescription()
            r11.append(r13)
            java.lang.String r13 = ": Duplicate id 0x"
            r11.append(r13)
            java.lang.String r13 = java.lang.Integer.toHexString(r6)
            r11.append(r13)
            java.lang.String r13 = ", tag "
            r11.append(r13)
            r11.append(r8)
            java.lang.String r13 = ", or parent id 0x"
            r11.append(r13)
            java.lang.String r13 = java.lang.Integer.toHexString(r3)
            r11.append(r13)
            java.lang.String r13 = " with another fragment for "
            r11.append(r13)
            r11.append(r12)
            java.lang.String r11 = r11.toString()
            r10.<init>(r11)
            throw r10
        L194:
            return r0
    }

    @Override // android.view.LayoutInflater.Factory
    public final android.view.View onCreateView(java.lang.String r2, android.content.Context r3, android.util.AttributeSet r4) {
            r1 = this;
            r0 = 0
            android.view.View r1 = r1.onCreateView(r0, r2, r3, r4)
            return r1
    }
}
