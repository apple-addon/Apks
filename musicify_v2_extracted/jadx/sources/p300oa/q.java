package p300oa;

import com.apple.android.music.mediaapi.models.EditorialElement;
import com.apple.android.music.mediaapi.models.MediaEntity;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p308oi.a;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class q implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f67210a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p f67211b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Serializable f67212c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Serializable f67213d;

    public /* synthetic */ q(p pVar, Serializable serializable, Serializable serializable2, int i10) {
        this.f67210a = i10;
        this.f67211b = pVar;
        this.f67212c = serializable;
        this.f67213d = serializable2;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f67210a) {
            case 0:
                this.f67211b.invoke((MediaEntity) this.f67212c, Boolean.valueOf(l.c(((EditorialElement) this.f67213d).getDisplayStyle(), EditorialElement.DisplayStyle.EXPANDED)));
                break;
            default:
                this.f67211b.invoke((String) this.f67212c, (String) this.f67213d);
                break;
        }
        return Unit.f62964a;
    }
}
