package com.apple.mediaservices.amskit.ageassurance;

import android.content.Context;
import kotlin.Unit;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class a implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51796a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f51797b;

    public /* synthetic */ a(int i10, p308oi.a aVar) {
        this.f51796a = i10;
        this.f51797b = aVar;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f51796a) {
            case 0:
                return GoogleAgeSignalsProvider._init_$lambda$0(this.f51797b, (Context) obj);
            default:
                this.f51797b.invoke();
                return Unit.f62964a;
        }
    }
}
