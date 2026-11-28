package p005a3;

import Y2.c;
import Y2.f;
import Z2.C2758i;
import android.os.Bundle;
import android.os.Parcel;
import androidx.glance.appwidget.action.ActionCallbackBroadcastReceiver;
import androidx.glance.appwidget.protobuf.AbstractC2886i;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import p308oi.l;
import p506z0.InterfaceC7000t0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28742a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f28743b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f28744c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f28745d;

    public /* synthetic */ b(Object obj, Object obj2, Object obj3, int i10) {
        this.f28742a = i10;
        this.f28743b = obj;
        this.f28744c = obj2;
        this.f28745d = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.l
    public final Object invoke(Object obj) {
        Object obj2 = this.f28744c;
        Object obj3 = this.f28743b;
        Object obj4 = this.f28745d;
        switch (this.f28742a) {
            case 0:
                c3.b.a aVar = (c3.b.a) obj;
                int i10 = ActionCallbackBroadcastReceiver.f31208a;
                c3.b.f.a aVarX = c3.b.f.x();
                aVarX.f();
                c3.b.f.r((c3.b.f) aVarX.f31385b, (String) obj3);
                aVarX.f();
                c3.b.f.s((c3.b.f) aVarX.f31385b, ((C2758i) obj2).f27770a);
                Map mapUnmodifiableMap = Collections.unmodifiableMap(((f) obj4).f26606a);
                ArrayList arrayList = new ArrayList(mapUnmodifiableMap.size());
                for (Map.Entry entry : mapUnmodifiableMap.entrySet()) {
                    c.a aVar2 = (c.a) entry.getKey();
                    arrayList.add(new Pair(aVar2.f26603a, entry.getValue()));
                }
                Pair[] pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
                Bundle bundleA = p352r2.c.a(new Pair("ActionCallbackBroadcastReceiver:parameters", p352r2.c.a((Pair[]) Arrays.copyOf(pairArr, pairArr.length))));
                Parcel parcelObtain = Parcel.obtain();
                bundleA.writeToParcel(parcelObtain, 0);
                byte[] bArrMarshall = parcelObtain.marshall();
                parcelObtain.recycle();
                AbstractC2886i.f fVar = AbstractC2886i.f31288b;
                AbstractC2886i.f fVarF = AbstractC2886i.f(bArrMarshall, 0, bArrMarshall.length);
                aVarX.f();
                c3.b.f.t((c3.b.f) aVarX.f31385b, fVarF);
                c3.b.f fVarC = aVarX.c();
                aVar.f();
                p049c3.b.v((p049c3.b) aVar.f31385b, fVarC);
                break;
            default:
                HashMap<String, String> map = PlaylistEditCoverFragment.f38841g;
                PlaylistEditCoverFragment.w1((PlaylistEditCoverFragment) obj3, (String) obj, (String) ((InterfaceC7000t0) obj4).getValue(), (InterfaceC7000t0) obj2);
                break;
        }
        return Unit.f62964a;
    }
}
