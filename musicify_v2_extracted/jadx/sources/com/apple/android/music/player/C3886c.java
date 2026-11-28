package com.apple.android.music.player;

import J4.g4;
import androidx.lifecycle.AbstractC2922u;
import com.apple.android.music.model.BaseContentItem;
import com.apple.android.music.model.PlaybackItem;
import kotlin.Unit;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: com.apple.android.music.player.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3886c implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f46341a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f46342b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f46343c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f46344d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C3886c(String str, p509z3.y yVar, PlaybackItem playbackItem) {
        this.f46342b = str;
        this.f46343c = yVar;
        this.f46344d = (BaseContentItem) playbackItem;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [com.apple.android.music.model.BaseContentItem, com.apple.android.music.model.PlaybackItem] */
    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f46341a) {
            case 0:
                C3890e.f46362d.post(new g4((String) this.f46342b, (p509z3.y) this.f46343c, (BaseContentItem) this.f46344d));
                return Unit.f62964a;
            default:
                return Boolean.valueOf(((Boolean) ((InterfaceC7000t0) this.f46342b).getValue()).booleanValue() || ((Boolean) ((InterfaceC7000t0) this.f46343c).getValue()).booleanValue() || !((AbstractC2922u.b) ((InterfaceC7000t0) this.f46344d).getValue()).a(AbstractC2922u.b.RESUMED));
        }
    }

    public /* synthetic */ C3886c(InterfaceC7000t0 interfaceC7000t0, InterfaceC7000t0 interfaceC7000t1, InterfaceC7000t0 interfaceC7000t2) {
        this.f46342b = interfaceC7000t0;
        this.f46343c = interfaceC7000t1;
        this.f46344d = interfaceC7000t2;
    }
}
