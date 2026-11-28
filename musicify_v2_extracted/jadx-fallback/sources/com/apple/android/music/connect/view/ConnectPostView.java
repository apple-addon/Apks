package com.apple.android.music.connect.view;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@java.lang.Deprecated
public class ConnectPostView extends android.view.ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.apple.android.music.common.R0 f42962a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f42963b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final androidx.databinding.ViewDataBinding f42964c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.databinding.ViewDataBinding f42965d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.databinding.ViewDataBinding f42966e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.databinding.ViewDataBinding f42967f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final androidx.databinding.ViewDataBinding f42968g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.databinding.ViewDataBinding f42969h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.apple.android.music.model.ConnectPost f42970j;

    public ConnectPostView(android.content.Context r3) {
            r2 = this;
            r0 = 0
            r1 = 0
            r2.<init>(r3, r0, r1)
            return
    }

    public ConnectPostView(android.content.Context r2, android.util.AttributeSet r3) {
            r1 = this;
            r0 = 0
            r1.<init>(r2, r3, r0)
            return
    }

    public ConnectPostView(android.content.Context r2, android.util.AttributeSet r3, int r4) {
            r1 = this;
            r1.<init>(r2, r3, r4)
            android.content.Context r2 = r1.getContext()
            android.view.LayoutInflater r2 = android.view.LayoutInflater.from(r2)
            q8.W2 r3 = androidx.databinding.g.f30585b
            r4 = 2131558877(0x7f0d01dd, float:1.8743082E38)
            r0 = 0
            androidx.databinding.g.d(r2, r4, r1, r0, r3)
            q8.W2 r3 = androidx.databinding.g.f30585b
            r4 = 2131558873(0x7f0d01d9, float:1.8743074E38)
            androidx.databinding.ViewDataBinding r3 = androidx.databinding.g.d(r2, r4, r1, r0, r3)
            r1.f42964c = r3
            q8.W2 r3 = androidx.databinding.g.f30585b
            r4 = 2131558868(0x7f0d01d4, float:1.8743064E38)
            androidx.databinding.ViewDataBinding r3 = androidx.databinding.g.d(r2, r4, r1, r0, r3)
            r1.f42965d = r3
            q8.W2 r3 = androidx.databinding.g.f30585b
            r4 = 2131558869(0x7f0d01d5, float:1.8743066E38)
            androidx.databinding.ViewDataBinding r3 = androidx.databinding.g.d(r2, r4, r1, r0, r3)
            r1.f42966e = r3
            q8.W2 r3 = androidx.databinding.g.f30585b
            r4 = 2131558870(0x7f0d01d6, float:1.8743068E38)
            androidx.databinding.ViewDataBinding r3 = androidx.databinding.g.d(r2, r4, r1, r0, r3)
            r1.f42967f = r3
            q8.W2 r3 = androidx.databinding.g.f30585b
            r4 = 2131558871(0x7f0d01d7, float:1.874307E38)
            androidx.databinding.ViewDataBinding r3 = androidx.databinding.g.d(r2, r4, r1, r0, r3)
            r1.f42968g = r3
            q8.W2 r3 = androidx.databinding.g.f30585b
            r4 = 2131558872(0x7f0d01d8, float:1.8743072E38)
            androidx.databinding.ViewDataBinding r3 = androidx.databinding.g.d(r2, r4, r1, r0, r3)
            r1.f42969h = r3
            q8.W2 r3 = androidx.databinding.g.f30585b
            r4 = 2131558878(0x7f0d01de, float:1.8743084E38)
            androidx.databinding.g.d(r2, r4, r1, r0, r3)
            q8.W2 r3 = androidx.databinding.g.f30585b
            r4 = 2131558876(0x7f0d01dc, float:1.874308E38)
            androidx.databinding.g.d(r2, r4, r1, r0, r3)
            return
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r3, int r4, int r5, int r6, int r7) {
            r2 = this;
            int r3 = r2.getChildCount()
            r4 = 0
            r5 = r4
            r6 = r5
        L7:
            if (r5 >= r3) goto L1c
            android.view.View r7 = r2.getChildAt(r5)
            int r0 = r7.getMeasuredHeight()
            int r1 = r7.getMeasuredWidth()
            com.apple.android.music.utils.f1.k(r7, r4, r6, r1, r0)
            int r6 = r6 + r0
            int r5 = r5 + 1
            goto L7
        L1c:
            return
    }

    @Override // android.view.View
    public final void onMeasure(int r4, int r5) {
            r3 = this;
            r3.measureChildren(r4, r5)
            int r5 = r3.getChildCount()
            r0 = 0
            r1 = r0
        L9:
            if (r0 >= r5) goto L17
            android.view.View r2 = r3.getChildAt(r0)
            int r2 = r2.getMeasuredHeight()
            int r1 = r1 + r2
            int r0 = r0 + 1
            goto L9
        L17:
            r5 = 1073741824(0x40000000, float:2.0)
            int r5 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r5)
            super.onMeasure(r4, r5)
            return
    }

    public void setController(com.apple.android.music.common.R0 r5) {
            r4 = this;
            r4.f42962a = r5
            int r0 = r4.getChildCount()
            r1 = 0
        L7:
            if (r1 >= r0) goto L1e
            android.view.View r2 = r4.getChildAt(r1)
            androidx.databinding.DataBinderMapperImpl r3 = androidx.databinding.g.f30584a
            androidx.databinding.ViewDataBinding r2 = androidx.databinding.ViewDataBinding.o(r2)
            r3 = 95
            r2.j0(r3, r5)
            r2.n()
            int r1 = r1 + 1
            goto L7
        L1e:
            return
    }

    public void setPosition(int r6) {
            r5 = this;
            r5.f42963b = r6
            int r0 = r5.getChildCount()
            r1 = 0
        L7:
            if (r1 >= r0) goto L22
            android.view.View r2 = r5.getChildAt(r1)
            androidx.databinding.DataBinderMapperImpl r3 = androidx.databinding.g.f30584a
            androidx.databinding.ViewDataBinding r2 = androidx.databinding.ViewDataBinding.o(r2)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r6)
            r4 = 336(0x150, float:4.71E-43)
            r2.j0(r4, r3)
            r2.n()
            int r1 = r1 + 1
            goto L7
        L22:
            return
    }

    public void setPostCollectionItem(com.apple.android.music.model.CollectionItemView r6) {
            r5 = this;
            if (r6 == 0) goto La9
            boolean r0 = r6 instanceof com.apple.android.music.model.ConnectPost
            if (r0 == 0) goto La9
            com.apple.android.music.model.ConnectPost r6 = (com.apple.android.music.model.ConnectPost) r6
            r5.f42970j = r6
            r5.removeAllViews()
            com.apple.android.music.model.ConnectPost r6 = r5.f42970j
            java.lang.String r0 = r6.message
            r1 = 336(0x150, float:4.71E-43)
            r2 = 95
            r3 = 92
            if (r0 == 0) goto L46
            androidx.databinding.ViewDataBinding r0 = r5.f42964c
            r0.j0(r3, r6)
            com.apple.android.music.common.R0 r6 = r5.f42962a
            r0.j0(r2, r6)
            int r6 = r5.f42963b
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            r0.j0(r1, r6)
            r0.n()
            android.view.View r6 = r0.f30564d
            r4 = 2131363834(0x7f0a07fa, float:1.8347488E38)
            android.view.View r6 = r6.findViewById(r4)
            android.widget.TextView r6 = (android.widget.TextView) r6
            android.text.method.MovementMethod r4 = android.text.method.LinkMovementMethod.getInstance()
            r6.setMovementMethod(r4)
            android.view.View r6 = r0.f30564d
            r5.addView(r6)
        L46:
            com.apple.android.music.model.ConnectPost r6 = r5.f42970j
            com.apple.android.music.model.ConnectPost$PostTarget r6 = r6.getTarget()
            if (r6 == 0) goto L8d
            com.apple.android.music.model.ConnectPost r6 = r5.f42970j
            com.apple.android.music.model.ConnectPost$PostTarget r6 = r6.getTarget()
            int r6 = r6.getType()
            r0 = 1
            if (r6 == r0) goto L6f
            r0 = 4
            if (r6 == r0) goto L6c
            r0 = 9
            if (r6 == r0) goto L69
            r0 = 42
            if (r6 == r0) goto L6f
            androidx.databinding.ViewDataBinding r6 = r5.f42967f
            goto L71
        L69:
            androidx.databinding.ViewDataBinding r6 = r5.f42966e
            goto L71
        L6c:
            androidx.databinding.ViewDataBinding r6 = r5.f42969h
            goto L71
        L6f:
            androidx.databinding.ViewDataBinding r6 = r5.f42965d
        L71:
            com.apple.android.music.model.ConnectPost r0 = r5.f42970j
            r6.j0(r3, r0)
            com.apple.android.music.common.R0 r0 = r5.f42962a
            r6.j0(r2, r0)
            int r0 = r5.f42963b
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r6.j0(r1, r0)
            r6.n()
            android.view.View r6 = r6.f30564d
            r5.addView(r6)
            return
        L8d:
            com.apple.android.music.model.ConnectPost r6 = r5.f42970j
            java.lang.String r6 = r6.getImageUrl()
            if (r6 == 0) goto La9
            com.apple.android.music.model.ConnectPost r6 = r5.f42970j
            androidx.databinding.ViewDataBinding r0 = r5.f42968g
            r0.j0(r3, r6)
            com.apple.android.music.common.R0 r6 = r5.f42962a
            r0.j0(r2, r6)
            r0.n()
            android.view.View r6 = r0.f30564d
            r5.addView(r6)
        La9:
            return
    }
}
