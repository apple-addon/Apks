package p282N8;

import com.apple.android.music.model.BaseResponse;
import java.util.ArrayList;
import java.util.Map;
import p083Dh.InterfaceC0873e;
import p163Hd.C1939b;

/* JADX INFO: renamed from: N8.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C3939k implements InterfaceC0873e<BaseResponse> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Map f13461a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C3938j f13462b;

    public C3939k(C3938j c3938j, String str, Map map) {
        this.f13462b = c3938j;
        this.f13461a = map;
    }

    @Override // p083Dh.InterfaceC0873e
    public final void accept(BaseResponse baseResponse) throws Throwable {
        C1939b c1939b = C3938j.f13438h;
        Map map = this.f13461a;
        map.size();
        if (baseResponse.isSuccess()) {
            try {
                this.f13462b.f13448b.m6048a(new ArrayList(map.keySet()));
            } catch (Exception unused) {
                C1939b c1939b2 = C3938j.f13438h;
            }
        }
    }
}
