package p558b0;

import android.os.Bundle;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.radio3.RadioScheduleFragment;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21237p;
import p807p0.C21323a0;
import p807p0.InterfaceC21321Z;
import p984z0.InterfaceC25604n;
import vc.C23732k;

/* JADX INFO: renamed from: b0.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C9626P implements InterfaceC21237p {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f34863a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f34864b;

    public /* synthetic */ C9626P(int i10, ArrayList arrayList) {
        this.f34863a = 2;
        this.f34864b = arrayList;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(Object obj, Object obj2) {
        Object obj3 = this.f34864b;
        switch (this.f34863a) {
            case 0:
                Long l = (Long) obj2;
                if (C21323a0.m28082a((InterfaceC21321Z) obj3, l.longValue())) {
                    return l;
                }
                return null;
            case 1:
                int iIntValue = ((Integer) obj).intValue();
                List<? extends MediaEntity> entitiesInShelf = (List) obj2;
                int i10 = RadioScheduleFragment.f49582d;
                C19981l.m26525g(entitiesInShelf, "entitiesInShelf");
                ((RadioScheduleFragment) obj3).onLockupLongClicked(iIntValue, entitiesInShelf, new Bundle());
                return Unit.f64582a;
            default:
                ((Integer) obj2).getClass();
                C23732k.m30081c((ArrayList) obj3, (InterfaceC25604n) obj, C13017o.m16738m(1));
                return Unit.f64582a;
        }
    }

    public /* synthetic */ C9626P(Object obj, int i10) {
        this.f34863a = i10;
        this.f34864b = obj;
    }
}
