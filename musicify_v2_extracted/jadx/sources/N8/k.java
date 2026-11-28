package N8;

import com.apple.android.music.model.BaseResponse;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class k implements Dh.e<BaseResponse> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Map f13291a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f13292b;

    public k(j jVar, String str, Map map) {
        this.f13292b = jVar;
        this.f13291a = map;
    }

    @Override // Dh.e
    public final void accept(BaseResponse baseResponse) throws Throwable {
        Hd.b bVar = j.f13269h;
        Map map = this.f13291a;
        map.size();
        if (baseResponse.isSuccess()) {
            try {
                this.f13292b.f13278b.a(new ArrayList(map.keySet()));
            } catch (Exception unused) {
                Hd.b bVar2 = j.f13269h;
            }
        }
    }
}
