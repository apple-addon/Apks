package p242la;

import com.apple.android.music.figarometrics.events.ClickEvent;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p308oi.q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class S implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C5328d f63727a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f63728b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f63729c;

    public /* synthetic */ S(C5328d c5328d, String str, int i10) {
        this.f63727a = c5328d;
        this.f63728b = str;
        this.f63729c = i10;
    }

    @Override // p308oi.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Integer num = (Integer) obj;
        num.getClass();
        List list = (List) obj2;
        l.g(list, "list");
        l.g((ClickEvent.ClickTargetType) obj3, "<unused var>");
        this.f63727a.f63899h.k("FEATURED_CONTENT", this.f63728b, list, Integer.valueOf(this.f63729c), num);
        return Unit.f62964a;
    }
}
