package com.apple.android.music.common;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;
import p828q7.C21867k;
import p921w1.C24249H;
import p921w1.InterfaceC24253L;

/* JADX INFO: renamed from: com.apple.android.music.common.m0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C11922m0 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f42858a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f42859b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Serializable f42860c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f42861d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ Object f42862e;

    public /* synthetic */ C11922m0(MediaEntity mediaEntity, C11950t0 c11950t0, View view, int i10) {
        this.f42860c = mediaEntity;
        this.f42861d = c11950t0;
        this.f42862e = view;
        this.f42859b = i10;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        String string;
        switch (this.f42858a) {
            case 0:
                Bundle clickExtras = (Bundle) obj;
                C19981l.m26525g(clickExtras, "clickExtras");
                MediaEntity mediaEntity = (MediaEntity) this.f42860c;
                int contentType = mediaEntity.getContentType();
                C11950t0 c11950t0 = (C11950t0) this.f42861d;
                View view = (View) this.f42862e;
                int i10 = this.f42859b;
                if (contentType == 27) {
                    c11950t0.m16079c0(mediaEntity.toCollectionItemView(clickExtras), view, Integer.valueOf(i10));
                } else {
                    c11950t0.m16077a0(mediaEntity.toCollectionItemView(clickExtras), view, i10, null);
                }
                break;
            default:
                InterfaceC24253L semantics = (InterfaceC24253L) obj;
                C19981l.m26525g(semantics, "$this$semantics");
                C24249H.m30468h((String) this.f42860c, semantics);
                C21867k c21867k = (C21867k) this.f42861d;
                if (c21867k.f71218a) {
                    boolean zBooleanValue = c21867k.f71222e.invoke(Integer.valueOf(this.f42859b)).booleanValue();
                    Context context = (Context) this.f42862e;
                    if (zBooleanValue) {
                        string = context.getString(R.string.acccessibility_track_selected_for_deletion);
                        C19981l.m26522d(string);
                    } else {
                        string = context.getString(R.string.acccessibility_track_unselected_for_deletion);
                        C19981l.m26522d(string);
                    }
                    C24249H.m30476p(string, semantics);
                }
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C11922m0(String str, C21867k c21867k, int i10, Context context) {
        this.f42860c = str;
        this.f42861d = c21867k;
        this.f42859b = i10;
        this.f42862e = context;
    }
}
