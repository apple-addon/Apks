package com.apple.android.music.utils;

import android.R;
import android.content.Context;
import android.net.Uri;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.common.views.C3555n0;
import com.apple.android.music.common.views.o0.a;
import com.apple.android.music.model.CollectionItemView;
import p202ja.C5107c;
import p202ja.C5143u0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f51264a = 0;

    static {
        new MutableLiveData(Boolean.valueOf(C5143u0.c()));
        new MutableLiveData(Boolean.valueOf(C5143u0.e()));
    }

    public static String a(String str, CollectionItemView collectionItemView) {
        if (!collectionItemView.isImpressionEnabled()) {
            return str;
        }
        Uri uri = Uri.parse(collectionItemView.getUrl());
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        for (String str2 : uri.getQueryParameterNames()) {
            builderBuildUpon.appendQueryParameter(str2, uri.getQueryParameter(str2));
        }
        return builderBuildUpon.build().toString();
    }

    public static float b(float f10, Context context) {
        return f10 * context.getResources().getDisplayMetrics().density;
    }

    public static float c(float f10, Context context) {
        return f10 / context.getResources().getDisplayMetrics().density;
    }

    public static int d(Context context) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(R.attr.actionBarSize, typedValue, true)) {
            return TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics());
        }
        return 0;
    }

    public static int e(Context context) {
        return context.getResources().getInteger(com.apple.android.music.R.integer.grid_b_column_count);
    }

    @Deprecated
    public static boolean f() {
        int iIntValue = -1;
        try {
            C5107c.f60731a.getClass();
            iIntValue = ((Number) C5107c.f().d(C5107c.f60759v, -1)).intValue();
        } catch (Exception unused) {
        }
        return 2 == iIntValue;
    }

    public static DisplayMetrics g() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        return AppleMusicApplication.a.a().getResources().getDisplayMetrics();
    }

    public static Kh.u h(Context context, com.apple.android.music.common.views.p0 p0Var, CollectionItemView collectionItemView, CollectionItemView collectionItemView2, String str) {
        p0Var.getHeight();
        p0Var.getMeasuredWidth();
        p0Var.toString();
        Kh.o oVar = new Kh.o(p0Var.f42632c.i(Wh.a.f25063d), new D9.l(p0Var, context));
        Oh.f fVar = Wh.a.f25062c;
        Kh.u uVarL = oVar.l(fVar);
        com.apple.android.music.common.views.o0 o0Var = new com.apple.android.music.common.views.o0(context);
        o0Var.setItem(collectionItemView);
        o0Var.setSharePlatform(collectionItemView2);
        o0Var.getHeight();
        o0Var.getMeasuredWidth();
        o0Var.toString();
        Kh.u uVarL2 = new Kh.f(new Kh.o(o0Var.f42632c.i(Wh.a.f25063d), o0Var.new a(context)), new C3555n0(o0Var)).l(fVar);
        Fh.a.C0050a c0050a = new Fh.a.C0050a(new e1(context, p0Var, collectionItemView2, collectionItemView, str));
        int i10 = p522zh.c.f87519a;
        p522zh.j[] jVarArr = {uVarL, uVarL2};
        com.apple.android.music.library3.librarypin.j.i(i10, "bufferSize");
        return new Kh.z(jVarArr, c0050a, i10).l(fVar);
    }

    public static int i(Context context) {
        int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public static boolean j(Context context) {
        if (context == null) {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
            context = AppleMusicApplication.a.a();
        }
        return context.getResources().getBoolean(com.apple.android.music.R.bool.is_tablet);
    }

    public static void k(View view, int i10, int i11, int i12, int i13) {
        if (!(view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            view.layout(i10, i11, i12 + i10, i13 + i11);
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i14 = i10 + marginLayoutParams.leftMargin;
        int i15 = i11 + marginLayoutParams.topMargin;
        view.layout(i14, i15, i12 + i14, i13 + i15);
    }

    public static void l(Context context, RecyclerView recyclerView, int i10) {
        RecyclerView.n layoutManager = recyclerView.getLayoutManager();
        if (layoutManager == null || !(layoutManager instanceof GridLayoutManager)) {
            return;
        }
        ((GridLayoutManager) layoutManager).H1(i10);
        for (int i11 = 0; i11 < recyclerView.getItemDecorationCount(); i11++) {
            if (recyclerView.Q(i11) instanceof com.apple.android.music.common.F0) {
                ((com.apple.android.music.common.F0) recyclerView.Q(i11)).j(context, i10);
            }
        }
        recyclerView.S();
    }

    public static void m(View view) {
        if (view.getVisibility() != 8) {
            view.setVisibility(8);
        }
    }

    public static void n(View view) {
        if (view.getVisibility() != 0) {
            view.setVisibility(0);
        }
    }

    public static int o(int i10, int i11) {
        if (i10 == 0 || i11 > i10) {
            throw new IllegalArgumentException("Incorrect parameters for column calculations");
        }
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        int dimension = (int) AppleMusicApplication.a.a().getResources().getDimension(com.apple.android.music.R.dimen.middleMargin);
        return ((i11 - 1) * dimension) + ((((g().widthPixels - (((int) AppleMusicApplication.a.a().getResources().getDimension(com.apple.android.music.R.dimen.endMargin)) * 2)) - ((i10 - 1) * dimension)) / i10) * i11);
    }
}
