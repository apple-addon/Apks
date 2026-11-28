package com.apple.android.music.ui.modal;

import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class r implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51008a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.a f51009b;

    public /* synthetic */ r(int i10, p308oi.a aVar) {
        this.f51008a = i10;
        this.f51009b = aVar;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f51008a) {
            case 0:
                this.f51009b.invoke();
                return Unit.f62964a;
            default:
                float fFloatValue = ((Number) this.f51009b.invoke()).floatValue();
                if (fFloatValue < 0.0f) {
                    fFloatValue = 0.0f;
                }
                if (fFloatValue > 1.0f) {
                    fFloatValue = 1.0f;
                }
                return Float.valueOf(fFloatValue);
        }
    }
}
