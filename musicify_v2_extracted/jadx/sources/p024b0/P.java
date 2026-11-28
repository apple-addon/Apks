package p024b0;

import android.os.Bundle;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.radio3.RadioScheduleFragment;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p308oi.p;
import p311p0.C5617a0;
import p311p0.Z;
import p439vc.k;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class P implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34336a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f34337b;

    public /* synthetic */ P(int i10, ArrayList arrayList) {
        this.f34336a = 2;
        this.f34337b = arrayList;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        Object obj3 = this.f34337b;
        switch (this.f34336a) {
            case 0:
                Long l = (Long) obj2;
                if (C5617a0.a((Z) obj3, l.longValue())) {
                    return l;
                }
                return null;
            case 1:
                int iIntValue = ((Integer) obj).intValue();
                List<? extends MediaEntity> entitiesInShelf = (List) obj2;
                int i10 = RadioScheduleFragment.f48281d;
                l.g(entitiesInShelf, "entitiesInShelf");
                ((RadioScheduleFragment) obj3).onLockupLongClicked(iIntValue, entitiesInShelf, new Bundle());
                return Unit.f62964a;
            default:
                ((Integer) obj2).getClass();
                k.c((ArrayList) obj3, (InterfaceC6988n) obj, o.m(1));
                return Unit.f62964a;
        }
    }

    public /* synthetic */ P(Object obj, int i10) {
        this.f34336a = i10;
        this.f34337b = obj;
    }
}
