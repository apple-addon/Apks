package com.apple.android.music.collection.mediaapi.fragment;

import J4.C1483x;
import java.util.HashMap;
import kotlin.Unit;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3286h0 implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39148a;

    public /* synthetic */ C3286h0(int i10) {
        this.f39148a = i10;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) throws Exception {
        switch (this.f39148a) {
            case 0:
                p447w1.L clearAndSetSemantics = (p447w1.L) obj;
                HashMap<String, String> map = PlaylistEditCoverFragment.f38841g;
                kotlin.jvm.internal.l.g(clearAndSetSemantics, "$this$clearAndSetSemantics");
                return Unit.f62964a;
            case 1:
                return String.valueOf(((Integer) obj).intValue());
            case 2:
                ((Long) obj).longValue();
                return Unit.f62964a;
            case 3:
                C1483x it = (C1483x) obj;
                kotlin.jvm.internal.l.g(it, "it");
                it.I();
                return Unit.f62964a;
            case 4:
                p295o5.a _connection = (p295o5.a) obj;
                kotlin.jvm.internal.l.g(_connection, "_connection");
                p295o5.c cVarJ0 = _connection.J0("SELECT SUM(dataSize) FROM cached_entity");
                try {
                    Long lValueOf = null;
                    if (cVarJ0.H0() && !cVarJ0.N(0)) {
                        lValueOf = Long.valueOf(cVarJ0.n0(0));
                        break;
                    }
                    return lValueOf;
                } finally {
                    cVarJ0.close();
                }
            default:
                Y5.b.AbstractC0289b.C0290b state = (Y5.b.AbstractC0289b.C0290b) obj;
                kotlin.jvm.internal.l.g(state, "state");
                return Unit.f62964a;
        }
    }
}
