package p795oa;

import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: oa.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C21161q implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f68885a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21237p f68886b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Serializable f68887c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Serializable f68888d;

    public /* synthetic */ C21161q(InterfaceC21237p interfaceC21237p, Serializable serializable, Serializable serializable2, int i10) {
        this.f68885a = i10;
        this.f68886b = interfaceC21237p;
        this.f68887c = serializable;
        this.f68888d = serializable2;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f68885a) {
            case 0:
                this.f68886b.invoke((MediaEntity) this.f68887c, Boolean.valueOf(C19981l.m26521c(((EditorialElement) this.f68888d).getDisplayStyle(), EditorialElement.DisplayStyle.EXPANDED)));
                break;
            default:
                this.f68886b.invoke((String) this.f68887c, (String) this.f68888d);
                break;
        }
        return Unit.f64582a;
    }
}
