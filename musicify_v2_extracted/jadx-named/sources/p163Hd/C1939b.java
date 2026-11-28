package p163Hd;

import com.apple.android.music.library.LibraryPrimaryViewModel;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.gson.Gson;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.C19981l;
import p047C3.C0549w;
import p047C3.InterfaceC0540o;
import p083Dh.InterfaceC0873e;
import p174I3.C2216f;
import p195J3.InterfaceC2489b;
import p196J4.C2751n4;
import p216K3.InterfaceC3183h;
import p987z3.C25739r;

/* JADX INFO: renamed from: Hd.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C1939b implements C0549w.a, InterfaceC0540o, InterfaceC0873e {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f6280a;

    public /* synthetic */ C1939b(int i10) {
        this.f6280a = i10;
    }

    /* JADX INFO: renamed from: a */
    public static Object m3236a(Response response, Gson gson, Class cls, String str) {
        Object objFromJson = gson.fromJson(response.bodyAsString(), (Class<Object>) cls);
        C19981l.m26524f(objFromJson, str);
        return objFromJson;
    }

    /* JADX INFO: renamed from: b */
    public static Map m3237b(HashMap map) {
        return Collections.unmodifiableMap(new HashMap(map));
    }

    @Override // p047C3.InterfaceC0540o
    public void accept(Object obj) throws Throwable {
        switch (this.f6280a) {
            case 2:
                ((C2751n4) obj).mo4078I();
                break;
            case 3:
            default:
                LibraryPrimaryViewModel.lambda$loadEntirePageContent$8((Boolean) obj);
                break;
            case 4:
                ((ExecutorService) obj).shutdown();
                break;
        }
    }

    @Override // p047C3.C0549w.a
    public void invoke(Object obj) {
        switch (this.f6280a) {
            case 1:
                ((InterfaceC2489b) obj).getClass();
                break;
            default:
                ((InterfaceC3183h.a) obj).mo4977d();
                break;
        }
    }

    public /* synthetic */ C1939b(InterfaceC2489b.a aVar, C25739r c25739r, C2216f c2216f) {
        this.f6280a = 1;
    }
}
