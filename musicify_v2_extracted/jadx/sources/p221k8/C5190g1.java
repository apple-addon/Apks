package p221k8;

import androidx.lifecycle.A;
import androidx.lifecycle.AbstractC2922u;
import androidx.lifecycle.C;
import com.apple.android.music.concerts.ConcertHubLocationPickerFragment;

/* JADX INFO: renamed from: k8.g1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5190g1 implements A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ConcertHubLocationPickerFragment.c f62364a;

    public C5190g1(ConcertHubLocationPickerFragment.c cVar) {
        this.f62364a = cVar;
    }

    @Override // androidx.lifecycle.A
    public final void i(C c10, AbstractC2922u.a aVar) {
        if (aVar == AbstractC2922u.a.ON_RESUME) {
            this.f62364a.invoke();
        }
    }
}
