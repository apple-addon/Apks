package com.apple.android.music.browse;

import com.apple.android.music.library.fragments.C3625h;
import kotlin.Unit;
import p446w0.C6461n4;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f38380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C6461n4 f38381b;

    public /* synthetic */ l(C6461n4 c6461n4, int i10) {
        this.f38380a = i10;
        this.f38381b = c6461n4;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        C6461n4 c6461n4 = this.f38381b;
        switch (this.f38380a) {
            case 0:
                if (!c6461n4.d()) {
                    m mVar = m.f38382a;
                    m.f38383b.setValue(Boolean.FALSE);
                }
                break;
            default:
                if (!c6461n4.d()) {
                    C3625h c3625h = C3625h.f44011a;
                    C3625h.f44012b.setValue(null);
                }
                break;
        }
        return Unit.f62964a;
    }
}
