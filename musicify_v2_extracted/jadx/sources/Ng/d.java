package Ng;

import android.content.Context;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements Pg.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f13440a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f13441b;

    public /* synthetic */ d(Context context, String str) {
        this.f13440a = context;
        this.f13441b = str;
    }

    @Override // Pg.b
    public final Object get() {
        return new i(this.f13440a, this.f13441b);
    }
}
