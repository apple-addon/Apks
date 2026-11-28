package androidx.navigation.compose;

import androidx.lifecycle.AbstractC9159b0;
import androidx.lifecycle.SavedStateHandle;
import com.apple.android.music.mediaapi.models.PersonalSocialProfile;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p234L0.InterfaceC3413f;
import p340Q4.C4727a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0017\u0010\f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\f\u0010\u000b\u001a\u0004\b\r\u0010\u000eR(\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m26487d2 = {"Landroidx/navigation/compose/BackStackEntryIdViewModel;", "Landroidx/lifecycle/b0;", "Landroidx/lifecycle/SavedStateHandle;", PersonalSocialProfile.Attribute.HANDLE, "<init>", "(Landroidx/lifecycle/SavedStateHandle;)V", "", "onCleared", "()V", "", "IdKey", "Ljava/lang/String;", "id", "getId", "()Ljava/lang/String;", "LQ4/a;", "LL0/f;", "saveableStateHolderRef", "LQ4/a;", "getSaveableStateHolderRef", "()LQ4/a;", "setSaveableStateHolderRef", "(LQ4/a;)V", "navigation-compose_release"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
public final class BackStackEntryIdViewModel extends AbstractC9159b0 {
    public static final int $stable = 8;
    private final String IdKey = "SaveableStateHolder_BackStackEntryKey";
    private final String id;
    public C4727a<InterfaceC3413f> saveableStateHolderRef;

    public BackStackEntryIdViewModel(SavedStateHandle savedStateHandle) {
        String string = (String) savedStateHandle.m12790a("SaveableStateHolder_BackStackEntryKey");
        if (string == null) {
            string = UUID.randomUUID().toString();
            savedStateHandle.m12792c("SaveableStateHolder_BackStackEntryKey", string);
        }
        this.id = string;
    }

    public final String getId() {
        return this.id;
    }

    public final C4727a<InterfaceC3413f> getSaveableStateHolderRef() {
        C19981l.m26531m("saveableStateHolderRef");
        throw null;
    }

    @Override // androidx.lifecycle.AbstractC9159b0
    public void onCleared() {
        super.onCleared();
        getSaveableStateHolderRef();
        throw null;
    }

    public final void setSaveableStateHolderRef(C4727a<InterfaceC3413f> c4727a) {
    }
}
