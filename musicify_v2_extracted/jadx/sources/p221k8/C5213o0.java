package p221k8;

import N8.d;
import N8.q;
import Rb.I;
import com.apple.android.music.figarometrics.events.ClickEvent;
import com.apple.android.music.mediaapi.models.MediaEntity;
import com.apple.android.music.metrics.c;
import java.util.Map;
import kotlin.Unit;
import p308oi.a;
import p308oi.l;
import p506z0.InterfaceC7000t0;

/* JADX INFO: renamed from: k8.o0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C5213o0 implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f62465a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f62466b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f62467c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f62468d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f62469e;

    public /* synthetic */ C5213o0(Object obj, Object obj2, Object obj3, Object obj4, int i10) {
        this.f62465a = i10;
        this.f62466b = obj;
        this.f62467c = obj2;
        this.f62468d = obj3;
        this.f62469e = obj4;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f62465a) {
            case 0:
                ((l) this.f62466b).invoke(((InterfaceC7000t0) this.f62467c).getValue());
                ((a) this.f62468d).invoke();
                c.h((q) this.f62469e, ClickEvent.ClickTargetType.button, ClickEvent.ClickActionType.SUBMIT, "ShowConcerts", null, null, null, null, null, null, 992);
                break;
            default:
                MediaEntity mediaEntity = (MediaEntity) this.f62467c;
                I.c((String) this.f62466b, 0, "EditorialHero", mediaEntity.getContentType(), mediaEntity.getKind(), mediaEntity.getTitle(), null, null, false, (Map) this.f62468d, (d) this.f62469e, null, null, 6592);
                break;
        }
        return Unit.f62964a;
    }
}
