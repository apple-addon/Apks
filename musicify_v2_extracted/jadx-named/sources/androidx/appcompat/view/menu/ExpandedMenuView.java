package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import p821q.C21695X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ExpandedMenuView extends ListView implements C8606f.b, InterfaceC8611k, AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: b */
    public static final int[] f29774b = {R.attr.background, R.attr.divider};

    /* JADX INFO: renamed from: a */
    public C8606f f29775a;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.listViewStyle);
    }

    @Override // androidx.appcompat.view.menu.InterfaceC8611k
    /* JADX INFO: renamed from: a */
    public final void mo11203a(C8606f c8606f) {
        this.f29775a = c8606f;
    }

    @Override // androidx.appcompat.view.menu.C8606f.b
    /* JADX INFO: renamed from: d */
    public final boolean mo11204d(C8608h c8608h) {
        return this.f29775a.m11249q(c8608h, null, 0);
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i10, long j10) {
        mo11204d((C8608h) getAdapter().getItem(i10));
    }

    public ExpandedMenuView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        C21695X c21695xM28380f = C21695X.m28380f(context, attributeSet, f29774b, i10);
        TypedArray typedArray = c21695xM28380f.f70481b;
        if (typedArray.hasValue(0)) {
            setBackgroundDrawable(c21695xM28380f.m28382b(0));
        }
        if (typedArray.hasValue(1)) {
            setDivider(c21695xM28380f.m28382b(1));
        }
        c21695xM28380f.m28385g();
    }
}
