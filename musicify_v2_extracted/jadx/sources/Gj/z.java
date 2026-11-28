package Gj;

import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class z implements Fj.i<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f5575a;

    public z(String str) {
        this.f5575a = str;
    }

    @Override // Fj.i
    public final Iterator<String> iterator() {
        return new g(this.f5575a);
    }
}
