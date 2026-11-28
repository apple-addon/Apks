package com.apple.mediaservices.amskit.bindings;

import com.apple.android.music.playback.util.PlayerConstants;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"AMSKit/Core/Dialog Handling/DialogTextField.hpp"})
@Namespace("")
@Metadata(m26486d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0017\b\u0016\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\b\u001a\u00020\tH\u0082 J\t\u0010\n\u001a\u00020\u000bH\u0096 J\u0011\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000bH\u0096 J\u0013\u0010\u000e\u001a\u00020\t2\b\b\u0001\u0010\u000f\u001a\u00020\u0003H\u0097 J\u0011\u0010\u0010\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000bH\u0097 ¨\u0006\u0011"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/DialogTextFieldVector;", "Lorg/bytedeco/javacpp/Pointer;", "Lcom/apple/mediaservices/amskit/bindings/IMutableNativeVector;", "Lcom/apple/mediaservices/amskit/bindings/DialogTextField;", "values", "", "<init>", "(Ljava/util/Collection;)V", "allocate", "", PlayerConstants.KEY_PLAYBACK_ASSET_SIZE, "", "reserve", "i", "pushBack", "dialogAction", "at", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@Name({"std::vector<AMSCore::DialogTextField>"})
public final class DialogTextFieldVector extends Pointer implements IMutableNativeVector<DialogTextField> {
    public DialogTextFieldVector(Collection<? extends DialogTextField> values) {
        C19981l.m26525g(values, "values");
        allocate();
        reserve(values.size());
        Iterator<? extends DialogTextField> it = values.iterator();
        while (it.hasNext()) {
            pushBack(it.next());
        }
    }

    private final native void allocate();

    @Override // com.apple.mediaservices.amskit.bindings.INativeVector
    @ByVal
    /* JADX INFO: renamed from: at */
    public native DialogTextField mo19695at(long i10);

    @Override // com.apple.mediaservices.amskit.bindings.IMutableNativeVector
    @Name({"push_back"})
    public native void pushBack(@ByVal DialogTextField dialogAction);

    @Override // com.apple.mediaservices.amskit.bindings.IMutableNativeVector
    public native void reserve(long i10);

    @Override // com.apple.mediaservices.amskit.bindings.INativeVector
    public native long size();
}
