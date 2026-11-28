package com.apple.android.music.player2;

import ai.InterfaceC8529f;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.playback.model.MediaPlayerTrackInfo;
import kotlin.Unit;
import p389Sb.C6072i5;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.player2.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C13999x implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f48768a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC8529f f48769b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f48770c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f48771d;

    public /* synthetic */ C13999x(InterfaceC8529f interfaceC8529f, Object obj, Object obj2, int i10) {
        this.f48768a = i10;
        this.f48769b = interfaceC8529f;
        this.f48770c = obj;
        this.f48771d = obj2;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        MediaEntity mediaEntityM8415f;
        switch (this.f48768a) {
            case 0:
                ((InterfaceC21237p) this.f48769b).invoke((EnumC13977m) this.f48770c, Integer.valueOf(((MediaPlayerTrackInfo) this.f48771d).getId()));
                break;
            default:
                C6072i5 c6072i5 = (C6072i5) this.f48770c;
                if (c6072i5 == null || (mediaEntityM8415f = c6072i5.m8415f()) == null) {
                    mediaEntityM8415f = (MediaEntity) this.f48771d;
                }
                ((InterfaceC21233l) this.f48769b).invoke(mediaEntityM8415f);
                break;
        }
        return Unit.f64582a;
    }
}
