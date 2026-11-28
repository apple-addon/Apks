package p542a3;

import android.os.Bundle;
import android.os.Parcel;
import androidx.glance.appwidget.action.ActionCallbackBroadcastReceiver;
import androidx.glance.appwidget.protobuf.AbstractC9094i;
import com.apple.android.music.collection.mediaapi.fragment.PlaylistEditCoverFragment;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import p500Y2.AbstractC7898c;
import p500Y2.C7901f;
import p520Z2.C8124i;
import p574c3.C10122b;
import p803oi.InterfaceC21233l;
import p843r2.C22902c;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: a3.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C8389b implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f29150a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f29151b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f29152c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object f29153d;

    public /* synthetic */ C8389b(Object obj, Object obj2, Object obj3, int i10) {
        this.f29150a = i10;
        this.f29151b = obj;
        this.f29152c = obj2;
        this.f29153d = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        Object obj2 = this.f29152c;
        Object obj3 = this.f29151b;
        Object obj4 = this.f29153d;
        switch (this.f29150a) {
            case 0:
                C10122b.a aVar = (C10122b.a) obj;
                int i10 = ActionCallbackBroadcastReceiver.f31671a;
                C10122b.f.a aVarM14633x = C10122b.f.m14633x();
                aVarM14633x.m12760f();
                C10122b.f.m14629r((C10122b.f) aVarM14633x.f31850b, (String) obj3);
                aVarM14633x.m12760f();
                C10122b.f.m14630s((C10122b.f) aVarM14633x.f31850b, ((C8124i) obj2).f28162a);
                Map mapUnmodifiableMap = Collections.unmodifiableMap(((C7901f) obj4).f26964a);
                ArrayList arrayList = new ArrayList(mapUnmodifiableMap.size());
                for (Map.Entry entry : mapUnmodifiableMap.entrySet()) {
                    AbstractC7898c.a aVar2 = (AbstractC7898c.a) entry.getKey();
                    arrayList.add(new Pair(aVar2.f26961a, entry.getValue()));
                }
                Pair[] pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
                Bundle bundleM29230a = C22902c.m29230a(new Pair("ActionCallbackBroadcastReceiver:parameters", C22902c.m29230a((Pair[]) Arrays.copyOf(pairArr, pairArr.length))));
                Parcel parcelObtain = Parcel.obtain();
                bundleM29230a.writeToParcel(parcelObtain, 0);
                byte[] bArrMarshall = parcelObtain.marshall();
                parcelObtain.recycle();
                AbstractC9094i.f fVar = AbstractC9094i.f31752b;
                AbstractC9094i.f fVarM12525f = AbstractC9094i.m12525f(bArrMarshall, 0, bArrMarshall.length);
                aVarM14633x.m12760f();
                C10122b.f.m14631t((C10122b.f) aVarM14633x.f31850b, fVarM12525f);
                C10122b.f fVarM12758c = aVarM14633x.m12758c();
                aVar.m12760f();
                C10122b.m14588v((C10122b) aVar.f31850b, fVarM12758c);
                break;
            default:
                HashMap<String, String> map = PlaylistEditCoverFragment.f40012g;
                PlaylistEditCoverFragment.m15506w1((PlaylistEditCoverFragment) obj3, (String) obj, (String) ((InterfaceC25623t0) obj4).getValue(), (InterfaceC25623t0) obj2);
                break;
        }
        return Unit.f64582a;
    }
}
