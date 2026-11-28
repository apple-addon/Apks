package com.apple.android.music.library3;

import bi.C10076o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p419U0.C6543c;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: com.apple.android.music.library3.T */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C12951T implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f45749a;

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f45749a) {
            case 0:
                ((Integer) obj).intValue();
                MediaEntity entity = (MediaEntity) obj2;
                C19981l.m26525g(entity, "entity");
                return "recently-added-item-key-type:" + entity.getContentType() + "-pid:" + entity.getPersistentId();
            case 1:
                ((Boolean) obj).booleanValue();
                ((Boolean) obj2).booleanValue();
                return Unit.f64582a;
            default:
                C6543c c6543c = (C6543c) obj2;
                return c6543c == null ? false : C6543c.m8812b(c6543c.f22019a, 9205357640488583168L) ? Boolean.FALSE : C10076o.m14386p(Float.valueOf(Float.intBitsToFloat((int) (c6543c.f22019a >> 32))), Float.valueOf(Float.intBitsToFloat((int) (c6543c.f22019a & 4294967295L))));
        }
    }
}
