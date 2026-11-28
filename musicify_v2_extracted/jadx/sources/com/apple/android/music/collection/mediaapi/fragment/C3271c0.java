package com.apple.android.music.collection.mediaapi.fragment;

import androidx.fragment.app.ActivityC2871t;
import androidx.fragment.app.ComponentCallbacksC2867o;
import com.apple.android.music.R;
import com.apple.android.music.commerce.fragments.C3368b;
import com.apple.android.music.common.activity.BaseActivity;
import java.util.ArrayList;
import kotlin.Unit;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3271c0 {
    public static final void a(ComponentCallbacksC2867o componentCallbacksC2867o, int i10, p308oi.a<Unit> aVar) {
        kotlin.jvm.internal.l.g(componentCallbacksC2867o, "<this>");
        if (i10 <= 0) {
            aVar.invoke();
            return;
        }
        ActivityC2871t activity = componentCallbacksC2867o.getActivity();
        BaseActivity baseActivity = activity instanceof BaseActivity ? (BaseActivity) activity : null;
        if (baseActivity == null) {
            return;
        }
        ArrayList<C3368b.d> arrayList = new ArrayList<>(2);
        arrayList.add(new C3368b.d(componentCallbacksC2867o.getString(R.string.cancel), null));
        C3368b.d dVar = new C3368b.d(componentCallbacksC2867o.getString(R.string.remove_songs_confirmation_button), new ViewOnClickListenerC3268b0(aVar, 0));
        dVar.f40231c = Integer.valueOf(baseActivity.getColor(R.color.destructive_action_text_color));
        C3368b.c cVarD = I6.P.d(arrayList, dVar);
        cVarD.f40223a = componentCallbacksC2867o.getResources().getQuantityString(R.plurals.remove_songs_confirmation_title, i10, Integer.valueOf(i10));
        cVarD.f40224b = componentCallbacksC2867o.getString(R.string.remove_songs_confirmation_message);
        cVarD.f40225c = arrayList;
        cVarD.f40226d = true;
        C3368b.e eVar = C3368b.e.HORIZONTAL;
        if (eVar != null) {
            cVarD.f40228f = eVar;
        }
        baseActivity.l0(cVarD);
    }
}
