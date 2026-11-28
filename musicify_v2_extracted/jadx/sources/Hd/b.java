package Hd;

import C3.C1004w;
import C3.InterfaceC0997o;
import I3.C1285f;
import J3.InterfaceC1328b;
import J4.n4;
import K3.InterfaceC1605h;
import com.apple.android.music.library.LibraryPrimaryViewModel;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.gson.Gson;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements C1004w.a, InterfaceC0997o, Dh.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6226a;

    public /* synthetic */ b(int i10) {
        this.f6226a = i10;
    }

    public static Object a(Response response, Gson gson, Class cls, String str) {
        Object objFromJson = gson.fromJson(response.bodyAsString(), (Class<Object>) cls);
        kotlin.jvm.internal.l.f(objFromJson, str);
        return objFromJson;
    }

    public static Map b(HashMap map) {
        return Collections.unmodifiableMap(new HashMap(map));
    }

    @Override // C3.InterfaceC0997o
    public void accept(Object obj) throws Throwable {
        switch (this.f6226a) {
            case 2:
                ((n4) obj).I();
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

    @Override // C3.C1004w.a
    public void invoke(Object obj) {
        switch (this.f6226a) {
            case 1:
                ((InterfaceC1328b) obj).getClass();
                break;
            default:
                ((InterfaceC1605h.a) obj).d();
                break;
        }
    }

    public /* synthetic */ b(InterfaceC1328b.a aVar, p509z3.r rVar, C1285f c1285f) {
        this.f6226a = 1;
    }
}
