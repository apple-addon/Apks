package com.apple.android.music.library3.librarypin;

import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class c implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44677a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p308oi.l f44678b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MediaEntity f44679c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f44680d;

    public /* synthetic */ c(p308oi.a aVar, p308oi.l lVar, MediaEntity mediaEntity) {
        this.f44680d = aVar;
        this.f44678b = lVar;
        this.f44679c = mediaEntity;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f44677a) {
            case 0:
                ((p308oi.a) this.f44680d).invoke();
                this.f44678b.invoke(this.f44679c);
                break;
            default:
                MediaEntity mediaEntity = this.f44679c;
                if (mediaEntity == null) {
                    mediaEntity = (MediaEntity) this.f44680d;
                }
                this.f44678b.invoke(mediaEntity);
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ c(p308oi.l lVar, MediaEntity mediaEntity, MediaEntity mediaEntity2) {
        this.f44678b = lVar;
        this.f44679c = mediaEntity;
        this.f44680d = mediaEntity2;
    }
}
