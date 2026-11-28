package com.apple.android.music.profiles;

import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mc.AbstractC20644s;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: com.apple.android.music.profiles.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C14065N implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f48944a = 0;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f48945b;

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f48944a) {
            case 0:
                Integer num = (Integer) obj;
                num.intValue();
                List<? extends MediaEntity> entities = (List) obj2;
                C19981l.m26525g(entities, "entities");
                ((C14042D) this.f48945b).f48876c.invoke(num, entities);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM16738m = C13017o.m16738m(1);
                ((AbstractC20644s) this.f48945b).m27208f1((InterfaceC25604n) obj, iM16738m);
                break;
        }
        return Unit.f64582a;
    }
}
