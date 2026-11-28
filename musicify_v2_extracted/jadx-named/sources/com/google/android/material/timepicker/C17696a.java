package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.C8839c;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.apple.android.music.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import p003A3.RunnableC0047b;
import p037Bf.C0385g;
import p037Bf.C0386h;
import p037Bf.C0388j;
import p472We.C7477a;
import p943x2.C24861E;
import p943x2.C24873Q;

/* JADX INFO: renamed from: com.google.android.material.timepicker.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C17696a extends ConstraintLayout {

    /* JADX INFO: renamed from: U */
    public final RunnableC0047b f56813U;

    /* JADX INFO: renamed from: V */
    public int f56814V;

    /* JADX INFO: renamed from: W */
    public final C0385g f56815W;

    public C17696a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i10, layoutParams);
        if (view.getId() == -1) {
            WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
            view.setId(View.generateViewId());
        }
        Handler handler = getHandler();
        if (handler != null) {
            RunnableC0047b runnableC0047b = this.f56813U;
            handler.removeCallbacks(runnableC0047b);
            handler.post(runnableC0047b);
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        mo22584q();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        Handler handler = getHandler();
        if (handler != null) {
            RunnableC0047b runnableC0047b = this.f56813U;
            handler.removeCallbacks(runnableC0047b);
            handler.post(runnableC0047b);
        }
    }

    /* JADX INFO: renamed from: q */
    public void mo22584q() {
        C8839c c8839c = new C8839c();
        c8839c.m11570e(this);
        HashMap map = new HashMap();
        for (int i10 = 0; i10 < getChildCount(); i10++) {
            View childAt = getChildAt(i10);
            if (childAt.getId() != R.id.circle_center && !"skip".equals(childAt.getTag())) {
                int i11 = (Integer) childAt.getTag(R.id.material_clock_level);
                if (i11 == null) {
                    i11 = 1;
                }
                if (!map.containsKey(i11)) {
                    map.put(i11, new ArrayList());
                }
                ((List) map.get(i11)).add(childAt);
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            List list = (List) entry.getValue();
            int iRound = ((Integer) entry.getKey()).intValue() == 2 ? Math.round(this.f56814V * 0.66f) : this.f56814V;
            Iterator it = list.iterator();
            float size = 0.0f;
            while (it.hasNext()) {
                C8839c.b bVar = c8839c.m11572i(((View) it.next()).getId()).f30748e;
                bVar.f30765A = R.id.circle_center;
                bVar.f30766B = iRound;
                bVar.f30767C = size;
                size += 360.0f / list.size();
            }
        }
        c8839c.m11568b(this);
    }

    @Override // android.view.View
    public final void setBackgroundColor(int i10) {
        this.f56815W.m667m(ColorStateList.valueOf(i10));
    }

    public C17696a(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        LayoutInflater.from(context).inflate(R.layout.material_radial_view_group, this);
        C0385g c0385g = new C0385g();
        this.f56815W = c0385g;
        C0386h c0386h = new C0386h(0.5f);
        C0388j.a aVarM682g = c0385g.f1299a.f1313a.m682g();
        aVarM682g.f1349e = c0386h;
        aVarM682g.f1350f = c0386h;
        aVarM682g.f1351g = c0386h;
        aVarM682g.f1352h = c0386h;
        c0385g.setShapeAppearanceModel(aVarM682g.m684a());
        this.f56815W.m667m(ColorStateList.valueOf(-1));
        C0385g c0385g2 = this.f56815W;
        WeakHashMap<View, C24873Q> weakHashMap = C24861E.f84630a;
        setBackground(c0385g2);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C7477a.f25352M, i10, 0);
        this.f56814V = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f56813U = new RunnableC0047b(this, 6);
        typedArrayObtainStyledAttributes.recycle();
    }
}
