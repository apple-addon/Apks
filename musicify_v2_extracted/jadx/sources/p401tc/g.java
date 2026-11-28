package p401tc;

import Gj.A;
import O2.e;
import O2.h;
import Z2.AbstractC2753f0;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.widget.RadioWidgetReceiver;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import p020ai.r;
import p042bi.n;
import p129fi.a;
import p150gi.c;
import p263mc.AbstractC5494m;
import p263mc.C5490i;
import p263mc.G;
import p455w9.InterfaceC6589a;
import p455w9.Q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class g extends AbstractC5494m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g f76238c = new g();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f76239d = g.class.getSimpleName();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e.a<String> f76240e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final e.a<String> f76241f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Class<?> f76242g;

    static {
        e.a<String> aVarD = h.d("radio-widget-cache");
        f76240e = aVarD;
        f76241f = aVarD;
        f76242g = RadioWidgetReceiver.class;
    }

    @Override // p263mc.AbstractC5494m
    public final e.a<String> a() {
        return f76241f;
    }

    @Override // p263mc.AbstractC5494m
    public final Class<?> b() {
        return f76242g;
    }

    @Override // p263mc.AbstractC5494m
    public final boolean c() {
        return false;
    }

    @Override // p263mc.AbstractC5494m
    public final String d() {
        return f76239d;
    }

    @Override // p263mc.AbstractC5494m
    public final AbstractC2753f0 e() {
        return d.f76228c;
    }

    @Override // p263mc.AbstractC5494m
    public final Object f(boolean z10, C5490i c5490i) {
        return j(c5490i);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0021  */
    public final ArrayList i(List list) {
        String title;
        G g10;
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MediaEntity mediaEntity = (MediaEntity) it.next();
            String id2 = mediaEntity.getId();
            if (id2 == null || (title = mediaEntity.getTitle()) == null) {
                g10 = null;
            } else {
                String str = !A.Q(title) ? title : null;
                if (str == null) {
                    g10 = null;
                } else {
                    g10 = new G(id2, str, mediaEntity.getImageUrl(), mediaEntity, false, false, null, null);
                }
            }
            if (g10 != null) {
                arrayList.add(g10);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(c cVar) {
        f fVar;
        MediaEntity[] data;
        if (cVar instanceof f) {
            fVar = (f) cVar;
            int i10 = fVar.f76237c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                fVar.f76237c = i10 - Integer.MIN_VALUE;
            } else {
                fVar = new f(this, cVar);
            }
        } else {
            fVar = new f(this, cVar);
        }
        Object objG = fVar.f76235a;
        a aVar = a.COROUTINE_SUSPENDED;
        int i11 = fVar.f76237c;
        if (i11 == 0) {
            r.b(objG);
            Map<String, String> mapO = p042bi.G.o(new Pair("filter[featured]", "apple-music-live-radio"));
            InterfaceC6589a interfaceC6589aH = E.a.h();
            fVar.f76237c = 1;
            objG = ((Q) interfaceC6589aH).G("stations", mapO, fVar);
            if (objG == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(objG);
        }
        MediaApiResponse mediaApiResponse = (MediaApiResponse) objG;
        if (mediaApiResponse == null || (data = mediaApiResponse.getData()) == null) {
            return null;
        }
        return n.m0(data);
    }
}
