package com.apple.android.music.profiles;

import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;
import kotlin.Unit;
import p263mc.AbstractC5499s;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class N implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47656a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f47657b;

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f47656a) {
            case 0:
                Integer num = (Integer) obj;
                num.intValue();
                List<? extends MediaEntity> entities = (List) obj2;
                kotlin.jvm.internal.l.g(entities, "entities");
                ((D) this.f47657b).f47589c.invoke(num, entities);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM = com.apple.android.music.library3.librarypin.o.m(1);
                ((AbstractC5499s) this.f47657b).f1((InterfaceC6988n) obj, iM);
                break;
        }
        return Unit.f62964a;
    }
}
