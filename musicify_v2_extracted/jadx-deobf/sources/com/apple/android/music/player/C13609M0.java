package com.apple.android.music.player;

import com.apple.android.medialibrary.results.SVMediaError;
import java.util.Objects;
import kotlin.jvm.internal.C19981l;
import p394Sh.AbstractC6206b;

/* JADX INFO: renamed from: com.apple.android.music.player.M0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C13609M0 extends AbstractC6206b {
    @Override // p1000zh.InterfaceC25929o
    public final void onError(Throwable e10) {
        C19981l.m26525g(e10, "e");
        C13606L0 c13606l0 = C13606L0.f47246a;
        e10.getMessage();
    }

    @Override // p1000zh.InterfaceC25929o, p452Ve.InterfaceC7197g
    public final void onSuccess(Object obj) {
        SVMediaError svMediaError = (SVMediaError) obj;
        C19981l.m26525g(svMediaError, "svMediaError");
        C13606L0 c13606l0 = C13606L0.f47246a;
        Objects.toString(svMediaError.code());
    }
}
