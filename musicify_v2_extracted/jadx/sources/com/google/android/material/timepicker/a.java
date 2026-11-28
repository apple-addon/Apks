package com.google.android.material.timepicker;

import Bf.g;
import Bf.h;
import Bf.j;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.apple.android.music.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import p468x2.E;
import p468x2.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class a extends ConstraintLayout {

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final A3.b f55340U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public int f55341V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final g f55342W;

    public a(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i10, layoutParams);
        if (view.getId() == -1) {
            WeakHashMap<View, Q> weakHashMap = E.f82782a;
            view.setId(View.generateViewId());
        }
        Handler handler = getHandler();
        if (handler != null) {
            A3.b bVar = this.f55340U;
            handler.removeCallbacks(bVar);
            handler.post(bVar);
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        q();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        Handler handler = getHandler();
        if (handler != null) {
            A3.b bVar = this.f55340U;
            handler.removeCallbacks(bVar);
            handler.post(bVar);
        }
    }

    public void q() {
        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
        cVar.e(this);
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
            int iRound = ((Integer) entry.getKey()).intValue() == 2 ? Math.round(this.f55341V * 0.66f) : this.f55341V;
            Iterator it = list.iterator();
            float size = 0.0f;
            while (it.hasNext()) {
                androidx.constraintlayout.widget.c.b bVar = cVar.i(((View) it.next()).getId()).f30303e;
                bVar.f30319A = R.id.circle_center;
                bVar.f30320B = iRound;
                bVar.f30321C = size;
                size += 360.0f / list.size();
            }
        }
        cVar.b(this);
    }

    @Override // android.view.View
    public final void setBackgroundColor(int i10) {
        this.f55342W.m(ColorStateList.valueOf(i10));
    }

    public a(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        LayoutInflater.from(context).inflate(R.layout.material_radial_view_group, this);
        g gVar = new g();
        this.f55342W = gVar;
        h hVar = new h(0.5f);
        j.a aVarG = gVar.f1316a.f1329a.g();
        aVarG.f1363e = hVar;
        aVarG.f1364f = hVar;
        aVarG.f1365g = hVar;
        aVarG.f1366h = hVar;
        gVar.setShapeAppearanceModel(aVarG.a());
        this.f55342W.m(ColorStateList.valueOf(-1));
        g gVar2 = this.f55342W;
        WeakHashMap<View, Q> weakHashMap = E.f82782a;
        setBackground(gVar2);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, We.a.f25017M, i10, 0);
        this.f55341V = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f55340U = new A3.b(this, 6);
        typedArrayObtainStyledAttributes.recycle();
    }
}
