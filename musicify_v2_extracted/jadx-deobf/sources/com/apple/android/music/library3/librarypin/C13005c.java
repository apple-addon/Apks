package com.apple.android.music.library3.librarypin;

import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.Unit;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: com.apple.android.music.library3.librarypin.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C13005c implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f45908a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21233l f45909b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ MediaEntity f45910c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f45911d;

    public /* synthetic */ C13005c(InterfaceC21222a interfaceC21222a, InterfaceC21233l interfaceC21233l, MediaEntity mediaEntity) {
        this.f45911d = interfaceC21222a;
        this.f45909b = interfaceC21233l;
        this.f45910c = mediaEntity;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f45908a) {
            case 0:
                ((InterfaceC21222a) this.f45911d).invoke();
                this.f45909b.invoke(this.f45910c);
                break;
            default:
                MediaEntity mediaEntity = this.f45910c;
                if (mediaEntity == null) {
                    mediaEntity = (MediaEntity) this.f45911d;
                }
                this.f45909b.invoke(mediaEntity);
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C13005c(InterfaceC21233l interfaceC21233l, MediaEntity mediaEntity, MediaEntity mediaEntity2) {
        this.f45909b = interfaceC21233l;
        this.f45910c = mediaEntity;
        this.f45911d = mediaEntity2;
    }
}
