package com.apple.android.music.library3;

import com.apple.android.music.mediaapi.models.MediaEntity;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class T implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44519a;

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f44519a) {
            case 0:
                ((Integer) obj).intValue();
                MediaEntity entity = (MediaEntity) obj2;
                kotlin.jvm.internal.l.g(entity, "entity");
                return "recently-added-item-key-type:" + entity.getContentType() + "-pid:" + entity.getPersistentId();
            case 1:
                ((Boolean) obj).booleanValue();
                ((Boolean) obj2).booleanValue();
                return Unit.f62964a;
            default:
                U0.c cVar = (U0.c) obj2;
                return cVar == null ? false : U0.c.b(cVar.f21743a, 9205357640488583168L) ? Boolean.FALSE : p042bi.o.p(Float.valueOf(Float.intBitsToFloat((int) (cVar.f21743a >> 32))), Float.valueOf(Float.intBitsToFloat((int) (cVar.f21743a & 4294967295L))));
        }
    }
}
