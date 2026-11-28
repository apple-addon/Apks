package com.apple.android.music.profiles;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class g0 implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47739a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p069d1.a f47740b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p308oi.p f47741c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f47742d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f47743e;

    public /* synthetic */ g0(p069d1.a aVar, p308oi.p pVar, int i10, List list, int i11) {
        this.f47739a = i11;
        this.f47740b = aVar;
        this.f47741c = pVar;
        this.f47742d = i10;
        this.f47743e = list;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f47739a) {
            case 0:
                this.f47740b.a(0);
                this.f47741c.invoke(Integer.valueOf(this.f47742d), (ArrayList) this.f47743e);
                break;
            default:
                this.f47740b.a(0);
                this.f47741c.invoke(Integer.valueOf(this.f47742d), this.f47743e);
                break;
        }
        return Unit.f62964a;
    }
}
