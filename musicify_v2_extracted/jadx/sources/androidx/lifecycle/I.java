package androidx.lifecycle;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface I<T> {
    Object emit(T t9, Continuation<? super Unit> continuation);
}
