package Zg;

import com.apple.android.music.figarometrics.events.Event;
import java.io.IOException;

/* JADX INFO: renamed from: Zg.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2815g implements Ig.d<w> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2815g f28507a = new C2815g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Ig.c f28508b = Ig.c.a(Event.EVENT_TYPE);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Ig.c f28509c = Ig.c.a("sessionData");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Ig.c f28510d = Ig.c.a("applicationInfo");

    @Override // Ig.a
    public final void encode(Object obj, Ig.e eVar) throws IOException {
        w wVar = (w) obj;
        Ig.e eVar2 = eVar;
        eVar2.d(f28508b, wVar.f28572a);
        eVar2.d(f28509c, wVar.f28573b);
        eVar2.d(f28510d, wVar.f28574c);
    }
}
