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
import com.apple.android.music.common.C11501F0;
import com.apple.android.music.common.views.C12148n0;
import com.apple.android.music.common.views.C12150o0;
import com.apple.android.music.common.views.C12150o0.a;
import com.apple.android.music.common.views.C12152p0;
import com.apple.android.music.library3.librarypin.C13012j;
import com.apple.android.music.model.CollectionItemView;
import p075D9.C0835l;
import p1000zh.AbstractC25917c;
import p1000zh.InterfaceC25924j;
import p126Fh.C1434a;
import p230Kh.C3325f;
import p230Kh.C3334o;
import p230Kh.C3340u;
import p230Kh.C3345z;
import p311Oh.C4509f;
import p475Wh.C7482a;
import p712ja.C19422c;
import p712ja.C19465u0;

/* JADX INFO: renamed from: com.apple.android.music.utils.f1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public class C15557f1 {

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ int f52645a = 0;

    static {
        new MutableLiveData(Boolean.valueOf(C19465u0.m25821c()));
        new MutableLiveData(Boolean.valueOf(C19465u0.m25823e()));
    }

    /* JADX INFO: renamed from: a */
    public static String m19397a(String str, CollectionItemView collectionItemView) {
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

    /* JADX INFO: renamed from: b */
    public static float m19398b(float f10, Context context) {
        return f10 * context.getResources().getDisplayMetrics().density;
    }

    /* JADX INFO: renamed from: c */
    public static float m19399c(float f10, Context context) {
        return f10 / context.getResources().getDisplayMetrics().density;
    }

    /* JADX INFO: renamed from: d */
    public static int m19400d(Context context) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(R.attr.actionBarSize, typedValue, true)) {
            return TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics());
        }
        return 0;
    }

    /* JADX INFO: renamed from: e */
    public static int m19401e(Context context) {
        return context.getResources().getInteger(com.apple.android.music.R.integer.grid_b_column_count);
    }

    @Deprecated
    /* JADX INFO: renamed from: f */
    public static boolean m19402f() {
        int iIntValue = -1;
        try {
            C19422c.f62311a.getClass();
            iIntValue = ((Number) C19422c.m25780f().m25679d(C19422c.f62340v, -1)).intValue();
        } catch (Exception unused) {
        }
        return 2 == iIntValue;
    }

    /* JADX INFO: renamed from: g */
    public static DisplayMetrics m19403g() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        return AppleMusicApplication.C10541a.m15193a().getResources().getDisplayMetrics();
    }

    /* JADX INFO: renamed from: h */
    public static C3340u m19404h(Context context, C12152p0 c12152p0, CollectionItemView collectionItemView, CollectionItemView collectionItemView2, String str) {
        c12152p0.getHeight();
        c12152p0.getMeasuredWidth();
        c12152p0.toString();
        C3334o c3334o = new C3334o(c12152p0.f43838c.m32278i(C7482a.f25400d), new C0835l(c12152p0, context));
        C4509f c4509f = C7482a.f25399c;
        C3340u c3340uM32280l = c3334o.m32280l(c4509f);
        C12150o0 c12150o0 = new C12150o0(context);
        c12150o0.setItem(collectionItemView);
        c12150o0.setSharePlatform(collectionItemView2);
        c12150o0.getHeight();
        c12150o0.getMeasuredWidth();
        c12150o0.toString();
        C3340u c3340uM32280l2 = new C3325f(new C3334o(c12150o0.f43838c.m32278i(C7482a.f25400d), c12150o0.new a(context)), new C12148n0(c12150o0)).m32280l(c4509f);
        C1434a.a aVar = new C1434a.a(new C15554e1(context, c12152p0, collectionItemView2, collectionItemView, str));
        int i10 = AbstractC25917c.f89470a;
        InterfaceC25924j[] interfaceC25924jArr = {c3340uM32280l, c3340uM32280l2};
        C13012j.m16724i(i10, "bufferSize");
        return new C3345z(interfaceC25924jArr, aVar, i10).m32280l(c4509f);
    }

    /* JADX INFO: renamed from: i */
    public static int m19405i(Context context) {
        int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m19406j(Context context) {
        if (context == null) {
            AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
            context = AppleMusicApplication.C10541a.m15193a();
        }
        return context.getResources().getBoolean(com.apple.android.music.R.bool.is_tablet);
    }

    /* JADX INFO: renamed from: k */
    public static void m19407k(View view, int i10, int i11, int i12, int i13) {
        if (!(view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            view.layout(i10, i11, i12 + i10, i13 + i11);
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i14 = i10 + marginLayoutParams.leftMargin;
        int i15 = i11 + marginLayoutParams.topMargin;
        view.layout(i14, i15, i12 + i14, i13 + i15);
    }

    /* JADX INFO: renamed from: l */
    public static void m19408l(Context context, RecyclerView recyclerView, int i10) {
        RecyclerView.AbstractC9413n layoutManager = recyclerView.getLayoutManager();
        if (layoutManager == null || !(layoutManager instanceof GridLayoutManager)) {
            return;
        }
        ((GridLayoutManager) layoutManager).m13337H1(i10);
        for (int i11 = 0; i11 < recyclerView.getItemDecorationCount(); i11++) {
            if (recyclerView.m13455Q(i11) instanceof C11501F0) {
                ((C11501F0) recyclerView.m13455Q(i11)).m15773j(context, i10);
            }
        }
        recyclerView.m13457S();
    }

    /* JADX INFO: renamed from: m */
    public static void m19409m(View view) {
        if (view.getVisibility() != 8) {
            view.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: n */
    public static void m19410n(View view) {
        if (view.getVisibility() != 0) {
            view.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: o */
    public static int m19411o(int i10, int i11) {
        if (i10 == 0 || i11 > i10) {
            throw new IllegalArgumentException("Incorrect parameters for column calculations");
        }
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        int dimension = (int) AppleMusicApplication.C10541a.m15193a().getResources().getDimension(com.apple.android.music.R.dimen.middleMargin);
        return ((i11 - 1) * dimension) + ((((m19403g().widthPixels - (((int) AppleMusicApplication.C10541a.m15193a().getResources().getDimension(com.apple.android.music.R.dimen.endMargin)) * 2)) - ((i10 - 1) * dimension)) / i10) * i11);
    }
}
