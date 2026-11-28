package p057cb;

import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.webcontainers.WebClientContext;
import com.apple.mediaservices.amskit.webcontainers.action.AppleBuyAction;
import kotlin.Unit;
import p308oi.p;

/* JADX INFO: renamed from: cb.c0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C3155c0 implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36944a;

    public /* synthetic */ C3155c0(int i10) {
        this.f36944a = i10;
    }

    @Override // p308oi.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f36944a) {
            case 0:
                ((Boolean) obj).booleanValue();
                ((Boolean) obj2).booleanValue();
                return Unit.f62964a;
            default:
                return AppleBuyAction.Companion.makeFactory$lambda$1((AMSAnyMap) obj, (WebClientContext) obj2);
        }
    }
}
