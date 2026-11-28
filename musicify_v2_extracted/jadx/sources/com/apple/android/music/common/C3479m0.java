package com.apple.android.music.common;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.apple.android.music.R;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.io.Serializable;
import kotlin.Unit;

/* JADX INFO: renamed from: com.apple.android.music.common.m0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3479m0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41665a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f41666b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Serializable f41667c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f41668d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f41669e;

    public /* synthetic */ C3479m0(MediaEntity mediaEntity, C3492t0 c3492t0, View view, int i10) {
        this.f41667c = mediaEntity;
        this.f41668d = c3492t0;
        this.f41669e = view;
        this.f41666b = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        String string;
        switch (this.f41665a) {
            case 0:
                Bundle clickExtras = (Bundle) obj;
                kotlin.jvm.internal.l.g(clickExtras, "clickExtras");
                MediaEntity mediaEntity = (MediaEntity) this.f41667c;
                int contentType = mediaEntity.getContentType();
                C3492t0 c3492t0 = (C3492t0) this.f41668d;
                View view = (View) this.f41669e;
                int i10 = this.f41666b;
                if (contentType == 27) {
                    c3492t0.c0(mediaEntity.toCollectionItemView(clickExtras), view, Integer.valueOf(i10));
                } else {
                    c3492t0.a0(mediaEntity.toCollectionItemView(clickExtras), view, i10, null);
                }
                break;
            default:
                p447w1.L semantics = (p447w1.L) obj;
                kotlin.jvm.internal.l.g(semantics, "$this$semantics");
                p447w1.H.h((String) this.f41667c, semantics);
                p337q7.k kVar = (p337q7.k) this.f41668d;
                if (kVar.f69510a) {
                    boolean zBooleanValue = kVar.f69514e.invoke(Integer.valueOf(this.f41666b)).booleanValue();
                    Context context = (Context) this.f41669e;
                    if (zBooleanValue) {
                        string = context.getString(R.string.acccessibility_track_selected_for_deletion);
                        kotlin.jvm.internal.l.d(string);
                    } else {
                        string = context.getString(R.string.acccessibility_track_unselected_for_deletion);
                        kotlin.jvm.internal.l.d(string);
                    }
                    p447w1.H.p(string, semantics);
                }
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ C3479m0(String str, p337q7.k kVar, int i10, Context context) {
        this.f41667c = str;
        this.f41668d = kVar;
        this.f41666b = i10;
        this.f41669e = context;
    }
}
