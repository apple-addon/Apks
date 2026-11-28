package androidx.lifecycle;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m26487d2 = {"Landroidx/lifecycle/SavedStateHandlesVM;", "Landroidx/lifecycle/b0;", "<init>", "()V", "", "", "Landroidx/lifecycle/SavedStateHandle;", "handles", "Ljava/util/Map;", "getHandles", "()Ljava/util/Map;", "lifecycle-viewmodel-savedstate"}, m26488k = 1, m26489mv = {2, 0, 0}, m26491xi = 48)
public final class SavedStateHandlesVM extends AbstractC9159b0 {
    private final Map<String, SavedStateHandle> handles = new LinkedHashMap();

    public final Map<String, SavedStateHandle> getHandles() {
        return this.handles;
    }
}
