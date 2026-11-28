package com.apple.android.music.player2;

import Sb.C2214i5;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.playback.model.MediaPlayerTrackInfo;
import kotlin.Unit;
import p020ai.InterfaceC2826f;

/* JADX INFO: renamed from: com.apple.android.music.player2.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C4006x implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47481a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC2826f f47482b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f47483c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f47484d;

    public /* synthetic */ C4006x(InterfaceC2826f interfaceC2826f, Object obj, Object obj2, int i10) {
        this.f47481a = i10;
        this.f47482b = interfaceC2826f;
        this.f47483c = obj;
        this.f47484d = obj2;
    }

    @Override // p308oi.a
    public final Object invoke() {
        MediaEntity mediaEntityF;
        switch (this.f47481a) {
            case 0:
                ((p308oi.p) this.f47482b).invoke((EnumC3996m) this.f47483c, Integer.valueOf(((MediaPlayerTrackInfo) this.f47484d).getId()));
                break;
            default:
                C2214i5 c2214i5 = (C2214i5) this.f47483c;
                if (c2214i5 == null || (mediaEntityF = c2214i5.f()) == null) {
                    mediaEntityF = (MediaEntity) this.f47484d;
                }
                ((p308oi.l) this.f47482b).invoke(mediaEntityF);
                break;
        }
        return Unit.f62964a;
    }
}
