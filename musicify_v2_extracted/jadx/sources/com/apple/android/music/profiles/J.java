package com.apple.android.music.profiles;

import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class J implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f47646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f47647b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f47648c;

    public /* synthetic */ J(Object obj, int i10, Object obj2) {
        this.f47646a = i10;
        this.f47647b = obj;
        this.f47648c = obj2;
    }

    @Override // p308oi.a
    public final Object invoke() {
        switch (this.f47646a) {
            case 0:
                String str = ((W.d) this.f47647b).f47682c.f47714c;
                if (str != null) {
                    ((D) this.f47648c).f47590d.invoke(str);
                }
                return Unit.f62964a;
            case 1:
                ((p308oi.a) this.f47647b).invoke();
                ((com.apple.android.music.ui.modal.V.b) this.f47648c).f50802c.invoke();
                return Unit.f62964a;
            default:
                MediaApiResponse mediaApiResponse = (MediaApiResponse) this.f47648c;
                return "approveFollowRequests rejected for " + ((String) this.f47647b) + " httpStatusCode=" + (mediaApiResponse != null ? mediaApiResponse.getHttpStatusCode() : null);
        }
    }
}
