package com.apple.android.music.collection.mediaapi.fragment;

import androidx.fragment.app.ActivityC9033t;
import androidx.fragment.app.ComponentCallbacksC9028o;
import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.C11378b;
import com.apple.android.music.common.activity.BaseActivity;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p177I6.C2282P;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.c0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C10964c0 {
    /* JADX INFO: renamed from: a */
    public static final void m15553a(ComponentCallbacksC9028o componentCallbacksC9028o, int i10, InterfaceC21222a<Unit> interfaceC21222a) {
        C19981l.m26525g(componentCallbacksC9028o, "<this>");
        if (i10 <= 0) {
            interfaceC21222a.invoke();
            return;
        }
        ActivityC9033t activity = componentCallbacksC9028o.getActivity();
        BaseActivity baseActivity = activity instanceof BaseActivity ? (BaseActivity) activity : null;
        if (baseActivity == null) {
            return;
        }
        ArrayList<C11378b.d> arrayList = new ArrayList<>(2);
        arrayList.add(new C11378b.d(componentCallbacksC9028o.getString(R.string.cancel), null));
        C11378b.d dVar = new C11378b.d(componentCallbacksC9028o.getString(R.string.remove_songs_confirmation_button), new ViewOnClickListenerC10960b0(interfaceC21222a, 0));
        dVar.f41414c = Integer.valueOf(baseActivity.getColor(R.color.destructive_action_text_color));
        C11378b.c cVarM3638d = C2282P.m3638d(arrayList, dVar);
        cVarM3638d.f41406a = componentCallbacksC9028o.getResources().getQuantityString(R.plurals.remove_songs_confirmation_title, i10, Integer.valueOf(i10));
        cVarM3638d.f41407b = componentCallbacksC9028o.getString(R.string.remove_songs_confirmation_message);
        cVarM3638d.f41408c = arrayList;
        cVarM3638d.f41409d = true;
        C11378b.e eVar = C11378b.e.HORIZONTAL;
        if (eVar != null) {
            cVarM3638d.f41411f = eVar;
        }
        baseActivity.mo15647l0(cVarM3638d);
    }
}
