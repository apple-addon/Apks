package com.apple.android.music.storeapi.model;

import ai.InterfaceC8527d;
import android.net.Uri;
import bi.C10085x;
import bi.C10086y;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.profiles.BaseProfileEpoxyController;
import com.apple.mediaservices.amskit.purchase.google.UpdateTokenTask;
import com.apple.mediaservices.amskit.purchase.google.VerifyEligibilityTask;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p003A3.C0051f;
import p170I.C2044B0;
import p195J3.C2519q;
import p306Oc.C4446c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000?\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0003\b\u008a\u0001\n\u0002\u0010 \n\u0002\u0010$\n\u0002\b-\n\u0002\u0018\u0002\n\u0002\bN\u0018\u0000 \u009e\u00022\u00020\u0001:\b\u009e\u0002\u009f\u0002 \u0002¡\u0002B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010ñ\u0001\u001a\u0005\u0018\u00010Ô\u00012\u0007\u0010ò\u0001\u001a\u00020\tJ&\u0010\u0094\u0002\u001a\u0018\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010¦\u0001\u0018\u00010¥\u00012\u0007\u0010\u0095\u0002\u001a\u00020\tJ\u0010\u0010\u0096\u0002\u001a\u000b\u0012\u0004\u0012\u00020\t\u0018\u00010¥\u0001J\u0007\u0010\u0097\u0002\u001a\u00020\u001aJ\u0007\u0010\u0098\u0002\u001a\u00020\u001aJ\u0007\u0010\u0099\u0002\u001a\u00020\u001aJ\u0007\u0010\u009a\u0002\u001a\u00020\u001aJ\u0007\u0010\u009b\u0002\u001a\u00020\u001aJ\u0007\u0010\u009c\u0002\u001a\u00020\u001aJ\u0007\u0010\u009d\u0002\u001a\u00020\u001aR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\n \n*\u0004\u0018\u00010\t0\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u001a\u0010\f\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0017\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000eR\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u001d\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001cR\u0011\u0010\u001e\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001cR\u0011\u0010\u001f\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u000eR\u0011\u0010!\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u000eR\u0011\u0010#\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u000eR\u0011\u0010%\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u000eR\u0011\u0010'\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u000eR\u0011\u0010)\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u000eR\u0011\u0010+\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u000eR\u0011\u0010-\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u000eR\u0011\u0010/\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001cR\u0011\u00100\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u001cR\u0011\u00101\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\u001cR\u0011\u00103\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\u000eR\u0011\u00105\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b6\u0010\u000eR\u0011\u00107\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b8\u0010\u000eR\u0011\u00109\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b:\u0010\u001cR\u0011\u0010;\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b<\u0010\u000eR\u0011\u0010=\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b>\u0010\u000eR\u0011\u0010?\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b@\u0010\u000eR\u0011\u0010A\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\bA\u0010\u001cR\u0011\u0010B\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\bC\u0010\u001cR\u0011\u0010D\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\bD\u0010\u001cR\u0011\u0010E\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\bE\u0010\u001cR\u0011\u0010F\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\bG\u0010\u0016R\u0011\u0010H\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\bI\u0010\u0016R\u0011\u0010J\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\bK\u0010\u0016R\u0011\u0010L\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\bM\u0010\u0016R\u0011\u0010N\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\bO\u0010\u0016R\u0011\u0010P\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\bQ\u0010\u0016R\u0011\u0010R\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\bR\u0010\u001cR\u0013\u0010S\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\bT\u0010\u000eR\u0013\u0010U\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\bV\u0010\u000eR\u0013\u0010W\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\bX\u0010\u000eR\u0013\u0010Y\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\bZ\u0010\u000eR\u0013\u0010[\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\\\u0010\u000eR\u0013\u0010]\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b^\u0010\u000eR\u0013\u0010_\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b`\u0010\u000eR\u0013\u0010a\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\bb\u0010\u000eR\u0013\u0010c\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\bd\u0010\u000eR\u0013\u0010e\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\bf\u0010\u000eR\u0013\u0010g\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\bh\u0010\u000eR\u0013\u0010i\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\bj\u0010\u000eR\u0013\u0010k\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\bl\u0010\u000eR\u0011\u0010m\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\bm\u0010\u001cR\u0011\u0010n\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\bn\u0010\u001cR\u0011\u0010o\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\bp\u0010\u001cR\u0011\u0010q\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\br\u0010\u0016R\u0011\u0010s\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\bt\u0010\u0016R\u0011\u0010u\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\bu\u0010\u001cR\u0011\u0010v\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\bw\u0010\u000eR\u0011\u0010x\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\by\u0010\u000eR\u0011\u0010z\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b{\u0010\u000eR\u0011\u0010|\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b}\u0010\u000eR\u0011\u0010~\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u007f\u0010\u000eR\u0013\u0010\u0080\u0001\u001a\u00020\t¢\u0006\t\n\u0000\u001a\u0005\b\u0081\u0001\u0010\u000eR\u0013\u0010\u0082\u0001\u001a\u00020\u001a¢\u0006\t\n\u0000\u001a\u0005\b\u0082\u0001\u0010\u001cR\u0013\u0010\u0083\u0001\u001a\u00020\t¢\u0006\t\n\u0000\u001a\u0005\b\u0084\u0001\u0010\u000eR\u0013\u0010\u0085\u0001\u001a\u00020\u0014¢\u0006\t\n\u0000\u001a\u0005\b\u0086\u0001\u0010\u0016R\u0015\u0010\u0087\u0001\u001a\u0004\u0018\u00010\t¢\u0006\t\n\u0000\u001a\u0005\b\u0088\u0001\u0010\u000eR\u0013\u0010\u0089\u0001\u001a\u00020\u001a¢\u0006\t\n\u0000\u001a\u0005\b\u008a\u0001\u0010\u001cR\u0013\u0010\u008b\u0001\u001a\u00020\u001a¢\u0006\t\n\u0000\u001a\u0005\b\u008c\u0001\u0010\u001cR\u0013\u0010\u008d\u0001\u001a\u00020\t¢\u0006\t\n\u0000\u001a\u0005\b\u008e\u0001\u0010\u000eR\u0013\u0010\u008f\u0001\u001a\u00020\u001a¢\u0006\t\n\u0000\u001a\u0005\b\u0090\u0001\u0010\u001cR\u0013\u0010\u0091\u0001\u001a\u00020\u001a¢\u0006\t\n\u0000\u001a\u0005\b\u0092\u0001\u0010\u001cR\u0013\u0010\u0093\u0001\u001a\u00020\t¢\u0006\t\n\u0000\u001a\u0005\b\u0094\u0001\u0010\u000eR\u0013\u0010\u0095\u0001\u001a\u00020\u001a¢\u0006\t\n\u0000\u001a\u0005\b\u0095\u0001\u0010\u001cR\u0013\u0010\u0096\u0001\u001a\u00020\t¢\u0006\t\n\u0000\u001a\u0005\b\u0097\u0001\u0010\u000eR\u0013\u0010\u0098\u0001\u001a\u00020\t¢\u0006\t\n\u0000\u001a\u0005\b\u0099\u0001\u0010\u000eR\u0013\u0010\u009a\u0001\u001a\u00020\u001a¢\u0006\t\n\u0000\u001a\u0005\b\u009b\u0001\u0010\u001cR\u0013\u0010\u009c\u0001\u001a\u00020\t¢\u0006\t\n\u0000\u001a\u0005\b\u009d\u0001\u0010\u000eR\u0013\u0010\u009e\u0001\u001a\u00020\t¢\u0006\t\n\u0000\u001a\u0005\b\u009f\u0001\u0010\u000eR\u0013\u0010 \u0001\u001a\u00020\u0014¢\u0006\t\n\u0000\u001a\u0005\b¡\u0001\u0010\u0016R\u0013\u0010¢\u0001\u001a\u00020\u001a¢\u0006\t\n\u0000\u001a\u0005\b£\u0001\u0010\u001cR(\u0010¤\u0001\u001a\u0016\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010¦\u00010¥\u0001¢\u0006\n\n\u0000\u001a\u0006\b§\u0001\u0010¨\u0001R\u0013\u0010©\u0001\u001a\u00020\u001a¢\u0006\t\n\u0000\u001a\u0005\b©\u0001\u0010\u001cR\u0011\u0010ª\u0001\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u001b\u0010«\u0001\u001a\t\u0012\u0004\u0012\u00020\t0¥\u0001¢\u0006\n\n\u0000\u001a\u0006\b¬\u0001\u0010¨\u0001R\u001b\u0010\u00ad\u0001\u001a\t\u0012\u0004\u0012\u00020\t0¥\u0001¢\u0006\n\n\u0000\u001a\u0006\b®\u0001\u0010¨\u0001R\u001b\u0010¯\u0001\u001a\t\u0012\u0004\u0012\u00020\t0¥\u0001¢\u0006\n\n\u0000\u001a\u0006\b°\u0001\u0010¨\u0001R\u0013\u0010±\u0001\u001a\u00020\t¢\u0006\t\n\u0000\u001a\u0005\b²\u0001\u0010\u000eR\u0013\u0010³\u0001\u001a\u00020\t¢\u0006\t\n\u0000\u001a\u0005\b´\u0001\u0010\u000eR\u0013\u0010µ\u0001\u001a\u00020\u0014¢\u0006\t\n\u0000\u001a\u0005\b¶\u0001\u0010\u0016R\u0013\u0010·\u0001\u001a\u00020\u0014¢\u0006\t\n\u0000\u001a\u0005\b¸\u0001\u0010\u0016R\u0013\u0010¹\u0001\u001a\u00020\u001a¢\u0006\t\n\u0000\u001a\u0005\bº\u0001\u0010\u001cR\u0013\u0010»\u0001\u001a\u00020\t¢\u0006\t\n\u0000\u001a\u0005\b¼\u0001\u0010\u000eR\u0013\u0010½\u0001\u001a\u00020\t¢\u0006\t\n\u0000\u001a\u0005\b¾\u0001\u0010\u000eR\u0013\u0010¿\u0001\u001a\u00020\t¢\u0006\t\n\u0000\u001a\u0005\bÀ\u0001\u0010\u000eR\u0013\u0010Á\u0001\u001a\u00020\t¢\u0006\t\n\u0000\u001a\u0005\bÂ\u0001\u0010\u000eR\u0013\u0010Ã\u0001\u001a\u00020\t¢\u0006\t\n\u0000\u001a\u0005\bÄ\u0001\u0010\u000eR\u0013\u0010Å\u0001\u001a\u00020\t¢\u0006\t\n\u0000\u001a\u0005\bÆ\u0001\u0010\u000eR\u0013\u0010Ç\u0001\u001a\u00020\t¢\u0006\t\n\u0000\u001a\u0005\bÈ\u0001\u0010\u000eR\u0013\u0010É\u0001\u001a\u00020\t¢\u0006\t\n\u0000\u001a\u0005\bÊ\u0001\u0010\u000eR\u0013\u0010Ë\u0001\u001a\u00020\t¢\u0006\t\n\u0000\u001a\u0005\bÌ\u0001\u0010\u000eR\u0013\u0010Í\u0001\u001a\u00020\t¢\u0006\t\n\u0000\u001a\u0005\bÎ\u0001\u0010\u000eR\u0013\u0010Ï\u0001\u001a\u00020\t¢\u0006\t\n\u0000\u001a\u0005\bÐ\u0001\u0010\u000eR\u0013\u0010Ñ\u0001\u001a\u00020\t¢\u0006\t\n\u0000\u001a\u0005\bÒ\u0001\u0010\u000eR\u0017\u0010Ó\u0001\u001a\u0005\u0018\u00010Ô\u0001¢\u0006\n\n\u0000\u001a\u0006\bÕ\u0001\u0010Ö\u0001R\u0017\u0010×\u0001\u001a\u0005\u0018\u00010Ô\u0001¢\u0006\n\n\u0000\u001a\u0006\bØ\u0001\u0010Ö\u0001R\u0017\u0010Ù\u0001\u001a\u0005\u0018\u00010Ô\u0001¢\u0006\n\n\u0000\u001a\u0006\bÚ\u0001\u0010Ö\u0001R\u0017\u0010Û\u0001\u001a\u0005\u0018\u00010Ô\u0001¢\u0006\n\n\u0000\u001a\u0006\bÜ\u0001\u0010Ö\u0001R\u0017\u0010Ý\u0001\u001a\u0005\u0018\u00010Ô\u0001¢\u0006\n\n\u0000\u001a\u0006\bÞ\u0001\u0010Ö\u0001R\u0017\u0010ß\u0001\u001a\u0005\u0018\u00010Ô\u0001¢\u0006\n\n\u0000\u001a\u0006\bà\u0001\u0010Ö\u0001R\u0013\u0010á\u0001\u001a\u00020\u0014¢\u0006\t\n\u0000\u001a\u0005\bâ\u0001\u0010\u0016R\u0017\u0010ã\u0001\u001a\u0005\u0018\u00010Ô\u0001¢\u0006\n\n\u0000\u001a\u0006\bä\u0001\u0010Ö\u0001R\u0017\u0010å\u0001\u001a\u0005\u0018\u00010Ô\u0001¢\u0006\n\n\u0000\u001a\u0006\bæ\u0001\u0010Ö\u0001R\u0015\u0010ç\u0001\u001a\u0004\u0018\u00010\t¢\u0006\t\n\u0000\u001a\u0005\bè\u0001\u0010\u000eR\u001d\u0010é\u0001\u001a\u000b\u0012\u0004\u0012\u00020\t\u0018\u00010¥\u0001¢\u0006\n\n\u0000\u001a\u0006\bê\u0001\u0010¨\u0001R\u0013\u0010ë\u0001\u001a\u00020\u0014¢\u0006\t\n\u0000\u001a\u0005\bì\u0001\u0010\u0016R\u0017\u0010í\u0001\u001a\u0005\u0018\u00010Ô\u0001¢\u0006\n\n\u0000\u001a\u0006\bî\u0001\u0010Ö\u0001R\u0013\u0010ï\u0001\u001a\u00020\u001a¢\u0006\t\n\u0000\u001a\u0005\bð\u0001\u0010\u001cR\u0013\u0010ó\u0001\u001a\u00020\u001a¢\u0006\t\n\u0000\u001a\u0005\bó\u0001\u0010\u001cR\u0013\u0010ô\u0001\u001a\u00020\u001a¢\u0006\t\n\u0000\u001a\u0005\bô\u0001\u0010\u001cR\u0013\u0010õ\u0001\u001a\u00020\u0014¢\u0006\t\n\u0000\u001a\u0005\bö\u0001\u0010\u0016R\u0013\u0010÷\u0001\u001a\u00020\u001a¢\u0006\t\n\u0000\u001a\u0005\b÷\u0001\u0010\u001cR\"\u0010ø\u0001\u001a\u0004\u0018\u00010\t8\u0006X\u0087\u0004¢\u0006\u0011\n\u0000\u0012\u0006\bù\u0001\u0010ú\u0001\u001a\u0005\bû\u0001\u0010\u000eR!\u0010ü\u0001\u001a\u000f\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010¦\u0001¢\u0006\n\n\u0000\u001a\u0006\bý\u0001\u0010þ\u0001R\u0015\u0010ÿ\u0001\u001a\u0004\u0018\u00010\t¢\u0006\t\n\u0000\u001a\u0005\b\u0080\u0002\u0010\u000eR*\u0010\u0081\u0002\u001a\u0018\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00010¦\u0001\u0018\u00010¥\u0001¢\u0006\n\n\u0000\u001a\u0006\b\u0082\u0002\u0010¨\u0001R\u001e\u0010\u0083\u0002\u001a\u0011\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0001\u0018\u00010¦\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0084\u0002\u001a\u000b\u0012\u0004\u0012\u00020\t\u0018\u00010¥\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0085\u0002\u001a\u00020\u001a¢\u0006\t\n\u0000\u001a\u0005\b\u0085\u0002\u0010\u001cR\u0013\u0010\u0086\u0002\u001a\u00020\u0014¢\u0006\t\n\u0000\u001a\u0005\b\u0087\u0002\u0010\u0016R\u0013\u0010\u0088\u0002\u001a\u00020\u0014¢\u0006\t\n\u0000\u001a\u0005\b\u0089\u0002\u0010\u0016R\u0013\u0010\u008a\u0002\u001a\u00020\u0014¢\u0006\t\n\u0000\u001a\u0005\b\u008b\u0002\u0010\u0016R\u0017\u0010\u008c\u0002\u001a\u0005\u0018\u00010Ô\u0001¢\u0006\n\n\u0000\u001a\u0006\b\u008d\u0002\u0010Ö\u0001R\u0013\u0010\u008e\u0002\u001a\u00020\t¢\u0006\t\n\u0000\u001a\u0005\b\u008f\u0002\u0010\u000eR\u0017\u0010\u0090\u0002\u001a\u0005\u0018\u00010Ô\u0001¢\u0006\n\n\u0000\u001a\u0006\b\u0091\u0002\u0010Ö\u0001R\u0017\u0010\u0092\u0002\u001a\u0005\u0018\u00010Ô\u0001¢\u0006\n\n\u0000\u001a\u0006\b\u0093\u0002\u0010Ö\u0001¨\u0006¢\u0002"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/BagConfig;", "", "bag", "Lcom/apple/android/music/storeapi/model/Bag;", "<init>", "(Lcom/apple/android/music/storeapi/model/Bag;)V", "getBag", "()Lcom/apple/android/music/storeapi/model/Bag;", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "toString", "getToString", "()Ljava/lang/String;", "setToString", "(Ljava/lang/String;)V", "storeVersionCode", "getStoreVersionCode", "playActivityPostFrequency", "", "getPlayActivityPostFrequency", "()I", "playActivityPostURL", "getPlayActivityPostURL", "playActivityPostAllPlayStarts", "", "getPlayActivityPostAllPlayStarts", "()Z", "isExplicitOffCountryFlag", "isExplicitAgeVerificationRequired", "explicitBadgeTreatment", "getExplicitBadgeTreatment", "studentVerificationURL", "getStudentVerificationURL", "storeFrontLanguage", "getStoreFrontLanguage", "storeFrontId", "getStoreFrontId", "bookkeeperGetUrl", "getBookkeeperGetUrl", "bookkeeperGetAllUrl", "getBookkeeperGetAllUrl", "bookkeeperPutUrl", "getBookkeeperPutUrl", "bookkeeperSyncUrl", "getBookkeeperSyncUrl", "isSearchLyricsEnabled", "isReplayInAppWebViewEnabled", "containsRadioKey", "getContainsRadioKey", "radioBaseUrl", "getRadioBaseUrl", "fetchMetaDataUrl", "getFetchMetaDataUrl", "likeEventUrl", "getLikeEventUrl", "containsRadioTabHeroKey", "getContainsRadioTabHeroKey", "hlsPrefetchKeyUrl", "getHlsPrefetchKeyUrl", "hlsServerUrl", "getHlsServerUrl", "fpsCertUrl", "getFpsCertUrl", "isConnectEnabled", "hasConnectRestrictions", "getHasConnectRestrictions", "isReportAConcernEnabled", "isResourceCacheEnabled", "searchResultsLimit", "getSearchResultsLimit", "searchSocialResultLimit", "getSearchSocialResultLimit", "searchSuggestionsLimit", "getSearchSuggestionsLimit", "searchResultsParseCount", "getSearchResultsParseCount", "searchSuggestionsTopResultsLimit", "getSearchSuggestionsTopResultsLimit", "searchSuggestionsTermsLimit", "getSearchSuggestionsTermsLimit", "isNaturalLanguageAvailable", "mediaApiDefaultDomain", "getMediaApiDefaultDomain", "mediaApiListenNowDomain", "getMediaApiListenNowDomain", "mediaApiSearchDomain", "getMediaApiSearchDomain", "mediaApiSearchHintsDomain", "getMediaApiSearchHintsDomain", "mediaApiSearchLandingDomain", "getMediaApiSearchLandingDomain", "mediaApiSearchQueryDomain", "getMediaApiSearchQueryDomain", "mediaApiLibraryDomain", "getMediaApiLibraryDomain", "mediaApiCatalogDomain", "getMediaApiCatalogDomain", "mediaApiSocialDomain", "getMediaApiSocialDomain", "mediaApiRadioDomain", "getMediaApiRadioDomain", "mediaApiBrowseDomain", "getMediaApiBrowseDomain", "mediaApiIntelligentPlaylistEdit", "getMediaApiIntelligentPlaylistEdit", "mediaApiConcertsHubDomain", "getMediaApiConcertsHubDomain", "isVideoSupported", "isAMFEnabled", "AMF_HasRestrictions", "getAMF_HasRestrictions", "partialHashMatchLength", "getPartialHashMatchLength", "AMF_FriendsDiscoveryInterval", "getAMF_FriendsDiscoveryInterval", "isAMF_FriendsDiscoveryEnabled", "financeAppBaseUrl", "getFinanceAppBaseUrl", "receiptsUrl", "getReceiptsUrl", "invoiceReductionSrv", "getInvoiceReductionSrv", "countryCode", "getCountryCode", "timeSyncedLyricsUrl", "getTimeSyncedLyricsUrl", "staticLyricsUrl", "getStaticLyricsUrl", "isDefaultLyricsOnDisabled", "lyricsShareSignaturePrefix", "getLyricsShareSignaturePrefix", "lyricsShareCharLimit", "getLyricsShareCharLimit", "lyricsLargerTextDefaultSetting", "getLyricsLargerTextDefaultSetting", "lyricsTranslationsEnabledByDefault", "getLyricsTranslationsEnabledByDefault", "lyricsTransliterationsEnabledByDefault", "getLyricsTransliterationsEnabledByDefault", "offlineLyricsTTL", "getOfflineLyricsTTL", "containsAndroidCommerceUrlsKey", "getContainsAndroidCommerceUrlsKey", "consumptionOnlyMode", "getConsumptionOnlyMode", "accountFlagsUrl", "getAccountFlagsUrl", "isAppleTVAvailable", "unsubscribedUpsellMarketingBaseUrl", "getUnsubscribedUpsellMarketingBaseUrl", "unsubscribedUpsellMarketingUrl", "getUnsubscribedUpsellMarketingUrl", "classicalExperienceEnabled", "getClassicalExperienceEnabled", "classicalExperienceAppBundleId", "getClassicalExperienceAppBundleId", "ratingWarningTitle", "getRatingWarningTitle", "ratingWarningThreshold", "getRatingWarningThreshold", "hasSignedActions", "getHasSignedActions", "signedActions", "", "", "getSignedActions", "()Ljava/util/List;", "isMliEnabled", "mliAppName", "mliAllowedUrls", "getMliAllowedUrls", "mliAppDomains", "getMliAppDomains", "mliDomainsToRedirectToBrowser", "getMliDomainsToRedirectToBrowser", "mliEntryUrl", "getMliEntryUrl", "mliReviewMatchesUrl", "getMliReviewMatchesUrl", "mliReviewDays", "getMliReviewDays", "mliBannerDays", "getMliBannerDays", "mliShowInitialBanner", "getMliShowInitialBanner", "mliKBArticleLink", "getMliKBArticleLink", "directAuthorizationCodeUrl", "getDirectAuthorizationCodeUrl", "mliEntryBannerTitle", "getMliEntryBannerTitle", "mliReviewDismissTitle", "getMliReviewDismissTitle", "mliReviewDismissMessage", "getMliReviewDismissMessage", "mliReviewDismissNegativeButton", "getMliReviewDismissNegativeButton", "mliReviewDismissPositiveButton", "getMliReviewDismissPositiveButton", "mliEntrySettingsTitle", "getMliEntrySettingsTitle", "mliEntrySettingsSummary", "getMliEntrySettingsSummary", "mliReviewSettingsTitle", "getMliReviewSettingsTitle", "mliReviewSettingsSummary", "getMliReviewSettingsSummary", "mliProgressText", "getMliProgressText", "redeemOfferUrl", "Landroid/net/Uri;", "getRedeemOfferUrl", "()Landroid/net/Uri;", "verifyEligibilityUrl", "getVerifyEligibilityUrl", "updateTokenUrl", "getUpdateTokenUrl", "musicOffersUrl", "getMusicOffersUrl", "changeSkuUrl", "getChangeSkuUrl", "deviceOffers", "getDeviceOffers", "subscriptionStatusRefreshIntervalInSeconds", "getSubscriptionStatusRefreshIntervalInSeconds", "redeemCodeSrvUrl", "getRedeemCodeSrvUrl", "radioGroupingUrl", "getRadioGroupingUrl", "affiliatesProcessRedirectUrl", "getAffiliatesProcessRedirectUrl", "affiliatesWhitelistedQueryParams", "getAffiliatesWhitelistedQueryParams", "hatTokenRefreshInterval", "getHatTokenRefreshInterval", "forgottenPasswordUrl", "getForgottenPasswordUrl", "encryptedLicense", "getEncryptedLicense", "getUrlFromBagKey", "key", "isAnthemEnabled", "isPlaylistEditFeatureInBeta", "playlistEditRevisionStackMaxSize", "getPlaylistEditRevisionStackMaxSize", "isConcertsEnabled", "reportConcernUrl", "getReportConcernUrl$annotations", "()V", "getReportConcernUrl", "externalAppIntegrity", "getExternalAppIntegrity", "()Ljava/util/Map;", "storefrontHeaderSuffix", "getStorefrontHeaderSuffix", "mobileNetworkConstraints", "getMobileNetworkConstraints", "reportConcernDictionary", "disabledQuickActionsDictionary", "isMusicChannelsSubscriptionEnabled", "musicChannelsFetchEndOffsetInSeconds", "getMusicChannelsFetchEndOffsetInSeconds", "musicChannelsFetchStartOffsetInSeconds", "getMusicChannelsFetchStartOffsetInSeconds", "musicChannelsMaxChannelSubscriptions", "getMusicChannelsMaxChannelSubscriptions", "pushRegisterUrl", "getPushRegisterUrl", "pushEnvironment", "getPushEnvironment", "pushAllowExplicitUrl", "getPushAllowExplicitUrl", "pushMusicEnableUrl", "getPushMusicEnableUrl", "getReportConcernCategories", "concernTypeKey", "getDisabledQuickActionsDictionary", "isMliEnabledServerSide", "hasBeats1", "isReceiptsEnabled", "isInvoiceSettingsEnabled", "isDefaultLyricsOn", "isPanamaEnabledServerSide", "isEnhancedAudioEnabled", "Companion", "BagValueReader", "BagContainsKey", "BagUrlReader", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class BagConfig {
    public static final String DIRECT_AUTHORIZATION_CODE_URL = "https://auth.itunes.apple.com/auth/v1/oauth/direct-authorization-code";
    private final int AMF_FriendsDiscoveryInterval;
    private final boolean AMF_HasRestrictions;
    private final String accountFlagsUrl;
    private final String affiliatesProcessRedirectUrl;
    private final List<String> affiliatesWhitelistedQueryParams;
    private final transient Bag bag;
    private final String bookkeeperGetAllUrl;
    private final String bookkeeperGetUrl;
    private final String bookkeeperPutUrl;
    private final String bookkeeperSyncUrl;
    private final Uri changeSkuUrl;
    private final String classicalExperienceAppBundleId;
    private final boolean classicalExperienceEnabled;
    private final boolean consumptionOnlyMode;
    private final boolean containsAndroidCommerceUrlsKey;
    private final boolean containsRadioKey;
    private final boolean containsRadioTabHeroKey;
    private final String countryCode;
    private final Uri deviceOffers;
    private final String directAuthorizationCodeUrl;
    private final List<String> disabledQuickActionsDictionary;
    private final boolean encryptedLicense;
    private final String explicitBadgeTreatment;
    private final Map<String, Object> externalAppIntegrity;
    private final String fetchMetaDataUrl;
    private final String financeAppBaseUrl;
    private final Uri forgottenPasswordUrl;
    private final String fpsCertUrl;
    private final boolean hasConnectRestrictions;
    private final boolean hasSignedActions;
    private final int hatTokenRefreshInterval;
    private final String hlsPrefetchKeyUrl;
    private final String hlsServerUrl;
    private final String invoiceReductionSrv;
    private final boolean isAMFEnabled;
    private final boolean isAMF_FriendsDiscoveryEnabled;
    private final boolean isAnthemEnabled;
    private final boolean isAppleTVAvailable;
    private final boolean isConcertsEnabled;
    private final boolean isConnectEnabled;
    private final boolean isDefaultLyricsOnDisabled;
    private final boolean isExplicitAgeVerificationRequired;
    private final boolean isExplicitOffCountryFlag;
    private final boolean isMliEnabled;
    private final boolean isMusicChannelsSubscriptionEnabled;
    private final boolean isNaturalLanguageAvailable;
    private final boolean isPlaylistEditFeatureInBeta;
    private final boolean isReplayInAppWebViewEnabled;
    private final boolean isReportAConcernEnabled;
    private final boolean isResourceCacheEnabled;
    private final boolean isSearchLyricsEnabled;
    private final boolean isVideoSupported;
    private final String likeEventUrl;
    private final String lyricsLargerTextDefaultSetting;
    private final int lyricsShareCharLimit;
    private final String lyricsShareSignaturePrefix;
    private final boolean lyricsTranslationsEnabledByDefault;
    private final boolean lyricsTransliterationsEnabledByDefault;
    private final String mediaApiBrowseDomain;
    private final String mediaApiCatalogDomain;
    private final String mediaApiConcertsHubDomain;
    private final String mediaApiDefaultDomain;
    private final String mediaApiIntelligentPlaylistEdit;
    private final String mediaApiLibraryDomain;
    private final String mediaApiListenNowDomain;
    private final String mediaApiRadioDomain;
    private final String mediaApiSearchDomain;
    private final String mediaApiSearchHintsDomain;
    private final String mediaApiSearchLandingDomain;
    private final String mediaApiSearchQueryDomain;
    private final String mediaApiSocialDomain;
    private final List<String> mliAllowedUrls;
    private final List<String> mliAppDomains;
    public final String mliAppName;
    private final int mliBannerDays;
    private final List<String> mliDomainsToRedirectToBrowser;
    private final String mliEntryBannerTitle;
    private final String mliEntrySettingsSummary;
    private final String mliEntrySettingsTitle;
    private final String mliEntryUrl;
    private final String mliKBArticleLink;
    private final String mliProgressText;
    private final int mliReviewDays;
    private final String mliReviewDismissMessage;
    private final String mliReviewDismissNegativeButton;
    private final String mliReviewDismissPositiveButton;
    private final String mliReviewDismissTitle;
    private final String mliReviewMatchesUrl;
    private final String mliReviewSettingsSummary;
    private final String mliReviewSettingsTitle;
    private final boolean mliShowInitialBanner;
    private final List<Map<String, Object>> mobileNetworkConstraints;
    private final int musicChannelsFetchEndOffsetInSeconds;
    private final int musicChannelsFetchStartOffsetInSeconds;
    private final int musicChannelsMaxChannelSubscriptions;
    private final Uri musicOffersUrl;
    private final String offlineLyricsTTL;
    private final int partialHashMatchLength;
    private final boolean playActivityPostAllPlayStarts;
    private final int playActivityPostFrequency;
    private final String playActivityPostURL;
    private final int playlistEditRevisionStackMaxSize;
    private final Uri pushAllowExplicitUrl;
    private final String pushEnvironment;
    private final Uri pushMusicEnableUrl;
    private final Uri pushRegisterUrl;
    private final String radioBaseUrl;
    private final Uri radioGroupingUrl;
    private final int ratingWarningThreshold;
    private final String ratingWarningTitle;
    private final String receiptsUrl;
    private final Uri redeemCodeSrvUrl;
    private final Uri redeemOfferUrl;
    private final Map<String, Object> reportConcernDictionary;
    private final String reportConcernUrl;
    private final int searchResultsLimit;
    private final int searchResultsParseCount;
    private final int searchSocialResultLimit;
    private final int searchSuggestionsLimit;
    private final int searchSuggestionsTermsLimit;
    private final int searchSuggestionsTopResultsLimit;
    private final List<Map<String, Object>> signedActions;
    private final String staticLyricsUrl;
    private final String storeFrontId;
    private final String storeFrontLanguage;
    private final String storeVersionCode;
    private final String storefrontHeaderSuffix;
    private final String studentVerificationURL;
    private final int subscriptionStatusRefreshIntervalInSeconds;
    private final String timeSyncedLyricsUrl;
    private final String unsubscribedUpsellMarketingBaseUrl;
    private final String unsubscribedUpsellMarketingUrl;
    private final Uri updateTokenUrl;
    private final Uri verifyEligibilityUrl;
    private final String TAG = "BagConfig";
    private String toString = "";

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\r\u001a\u00020\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/BagConfig$BagContainsKey;", "", "key", "", "defaultValue", "", "<init>", "(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Z)V", "getKey", "()Ljava/lang/String;", "getDefaultValue", "()Z", "containsKey", "value", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public final class BagContainsKey {
        private boolean containsKey;
        private final boolean defaultValue;
        private final String key;
        final /* synthetic */ BagConfig this$0;

        public BagContainsKey(BagConfig bagConfig, String key, boolean z10) {
            C19981l.m26525g(key, "key");
            this.this$0 = bagConfig;
            this.key = key;
            this.defaultValue = z10;
            Bag bag = bagConfig.getBag();
            if (bag != null && bag.valueFromPath((Object) null, key) != null) {
                z10 = true;
            }
            this.containsKey = z10;
            bagConfig.setToString(bagConfig.getToString() + key + " -> " + this.containsKey + "\n");
        }

        public final boolean getDefaultValue() {
            return this.defaultValue;
        }

        public final String getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: value, reason: from getter */
        public final boolean getContainsKey() {
            return this.containsKey;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\f\u001a\u0004\u0018\u00010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0010\u0010\f\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\r"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/BagConfig$BagUrlReader;", "", "key", "", "defaultValue", "Landroid/net/Uri;", "<init>", "(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Landroid/net/Uri;)V", "getKey", "()Ljava/lang/String;", "getDefaultValue", "()Landroid/net/Uri;", "value", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public final class BagUrlReader {
        private final Uri defaultValue;
        private final String key;
        final /* synthetic */ BagConfig this$0;
        private Uri value;

        public BagUrlReader(BagConfig bagConfig, String key, Uri uri) {
            String str;
            String strReplaceCookie;
            Uri uri2;
            C19981l.m26525g(key, "key");
            this.this$0 = bagConfig;
            this.key = key;
            this.defaultValue = uri;
            Bag bag = bagConfig.getBag();
            if (bag != null && (str = (String) bag.valueFromPath((Object) null, key)) != null && (strReplaceCookie = BagConfigKt.replaceCookie(str)) != null && (uri2 = Uri.parse(strReplaceCookie)) != null) {
                uri = uri2;
            }
            this.value = uri;
            bagConfig.setToString(bagConfig.getToString() + key + " -> " + this.value + "\n");
        }

        public final Uri getDefaultValue() {
            return this.defaultValue;
        }

        public final String getKey() {
            return this.key;
        }

        /* JADX INFO: renamed from: value, reason: from getter */
        public final Uri getValue() {
            return this.value;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0004\u0018\u0000*\n\b\u0000\u0010\u0001*\u0004\u0018\u00010\u00022\u00020\u0002B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\r\u001a\u00028\u0000¢\u0006\u0002\u0010\u000bR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0005\u001a\u00028\u0000¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0010\u0010\r\u001a\u00028\u0000X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\f¨\u0006\u000e"}, m26487d2 = {"Lcom/apple/android/music/storeapi/model/BagConfig$BagValueReader;", "T", "", "key", "", "defaultValue", "<init>", "(Lcom/apple/android/music/storeapi/model/BagConfig;Ljava/lang/String;Ljava/lang/Object;)V", "getKey", "()Ljava/lang/String;", "getDefaultValue", "()Ljava/lang/Object;", "Ljava/lang/Object;", "value", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public final class BagValueReader<T> {
        private final T defaultValue;
        private final String key;
        final /* synthetic */ BagConfig this$0;
        private T value;

        public BagValueReader(BagConfig bagConfig, String key, T t9) {
            Object objValueFromPath;
            C19981l.m26525g(key, "key");
            this.this$0 = bagConfig;
            this.key = key;
            this.defaultValue = t9;
            Bag bag = bagConfig.getBag();
            if (bag != null && (objValueFromPath = bag.valueFromPath(t9, key)) != null) {
                t9 = (T) objValueFromPath;
            }
            this.value = t9;
            bagConfig.setToString(bagConfig.getToString() + key + " -> " + this.value + "\n");
        }

        public final T getDefaultValue() {
            return this.defaultValue;
        }

        public final String getKey() {
            return this.key;
        }

        public final T value() {
            return this.value;
        }
    }

    public BagConfig(Bag bag) {
        this.bag = bag;
        C4446c.m6770h().m26785k();
        this.storeVersionCode = "1626";
        this.playActivityPostFrequency = ((Number) new BagValueReader(this, "play-activity-feed-post-frequency", 0).value()).intValue();
        this.playActivityPostURL = (String) C2519q.m4019a(this, "play-activity-feed-request-post-url", "");
        Boolean bool = Boolean.FALSE;
        this.playActivityPostAllPlayStarts = ((Boolean) new BagValueReader(this, "play-activity-feed-post-all-play-starts", bool).value()).booleanValue();
        this.isExplicitOffCountryFlag = ((Boolean) C2044B0.m3391c(this, "ExplicitOffAndPreferencesEnabled", bool)).booleanValue();
        this.isExplicitAgeVerificationRequired = ((Boolean) C2044B0.m3391c(this, "isExplicitContentAgeVerificationRequired", bool)).booleanValue();
        this.explicitBadgeTreatment = (String) C2519q.m4019a(this, "ExplicitContentBadgeTreatment", "");
        this.studentVerificationURL = (String) C2519q.m4019a(this, "studentVerificationUrl", "");
        this.storeFrontLanguage = (String) C2519q.m4019a(this, "language-tag", "");
        this.storeFrontId = (String) C2519q.m4019a(this, "storeFrontId", "");
        this.bookkeeperGetUrl = (String) C2519q.m4019a(this, "kvs-get", "");
        this.bookkeeperGetAllUrl = (String) C2519q.m4019a(this, "kvs-getall", "");
        this.bookkeeperPutUrl = (String) C2519q.m4019a(this, "loader, kvs-put", "");
        this.bookkeeperSyncUrl = (String) C2519q.m4019a(this, "kvs-sync.com.apple.upp", "");
        this.isSearchLyricsEnabled = ((Boolean) C2044B0.m3391c(this, "search-lyrics-enabled", bool)).booleanValue();
        this.isReplayInAppWebViewEnabled = ((Boolean) C2044B0.m3391c(this, "in-app-web-view-replay", bool)).booleanValue();
        this.containsRadioKey = new BagContainsKey(this, "radio", false).getContainsKey();
        this.radioBaseUrl = (String) C2519q.m4019a(this, "radio/base-url", "");
        this.fetchMetaDataUrl = (String) C2519q.m4019a(this, "radio/fetchMetadata-url", "");
        this.likeEventUrl = (String) C2519q.m4019a(this, "radio/like-event-url", "");
        this.containsRadioTabHeroKey = new BagContainsKey(this, "radioTab/hero", false).getContainsKey();
        this.hlsPrefetchKeyUrl = (String) C2519q.m4019a(this, "enhanced-audio/hls-prefetch-skd-urls/", "");
        this.hlsServerUrl = (String) C2519q.m4019a(this, "enhanced-audio/hls-key-server-url", "");
        this.fpsCertUrl = (String) C2519q.m4019a(this, "fps-cert", "");
        this.isConnectEnabled = ((Boolean) C2044B0.m3391c(this, "musicConnect2/isConnectEnabled", bool)).booleanValue();
        this.hasConnectRestrictions = ((Boolean) C2044B0.m3391c(this, "musicConnect2/hasRestrictions", bool)).booleanValue();
        this.isReportAConcernEnabled = ((Boolean) C2044B0.m3391c(this, "musicCommon/isReportAConcernEnabled", bool)).booleanValue();
        this.isResourceCacheEnabled = ((Boolean) C2044B0.m3391c(this, "musicCommon/mediaAPIClientResourceCacheEnabled", bool)).booleanValue();
        this.searchResultsLimit = ((Number) new BagValueReader(this, "musicCommon/search/resultsLimit", 0).value()).intValue();
        this.searchSocialResultLimit = ((Number) new BagValueReader(this, "musicCommon/search/socialResultsLimit", 0).value()).intValue();
        this.searchSuggestionsLimit = ((Number) new BagValueReader(this, "musicCommon/search/suggestionsLimit", 0).value()).intValue();
        this.searchResultsParseCount = ((Number) new BagValueReader(this, "musicCommon/search/resultsSparseCount", 0).value()).intValue();
        this.searchSuggestionsTopResultsLimit = ((Number) new BagValueReader(this, "musicCommon/search/suggestionsTopResultsLimit", 0).value()).intValue();
        this.searchSuggestionsTermsLimit = ((Number) new BagValueReader(this, "musicCommon/search/suggestionsTermsLimit", 0).value()).intValue();
        this.isNaturalLanguageAvailable = ((Boolean) C2044B0.m3391c(this, "musicCommon/search/naturalLanguageAvailable", bool)).booleanValue();
        this.mediaApiDefaultDomain = (String) C0051f.m132b(this, "ampMusicAPIDomains/default", null);
        this.mediaApiListenNowDomain = (String) C0051f.m132b(this, "ampMusicAPIDomains/listenNow", null);
        this.mediaApiSearchDomain = (String) C0051f.m132b(this, "ampMusicAPIDomains/search", null);
        this.mediaApiSearchHintsDomain = (String) C0051f.m132b(this, "ampMusicAPIDomains/searchHints", null);
        this.mediaApiSearchLandingDomain = (String) C0051f.m132b(this, "ampMusicAPIDomains/searchLanding", null);
        this.mediaApiSearchQueryDomain = (String) C0051f.m132b(this, "ampMusicAPIDomains/searchQuery", null);
        this.mediaApiLibraryDomain = (String) C0051f.m132b(this, "ampMusicAPIDomains/library", null);
        this.mediaApiCatalogDomain = (String) C0051f.m132b(this, "ampMusicAPIDomains/catalog", null);
        this.mediaApiSocialDomain = (String) C0051f.m132b(this, "ampMusicAPIDomains/social", null);
        this.mediaApiRadioDomain = (String) C0051f.m132b(this, "ampMusicAPIDomains/editorialContent", null);
        this.mediaApiBrowseDomain = (String) C0051f.m132b(this, "ampMusicAPIDomains/editorialContent", null);
        this.mediaApiIntelligentPlaylistEdit = (String) C0051f.m132b(this, "ampMusicAPIDomains/intelligentPlaylistEdit", null);
        this.mediaApiConcertsHubDomain = (String) C0051f.m132b(this, "ampMusicAPIDomains/concertsHub", null);
        this.isVideoSupported = new BagContainsKey(this, BaseProfileEpoxyController.MUSIC_VIDEOS, false).getContainsKey();
        this.isAMFEnabled = ((Boolean) C2044B0.m3391c(this, "musicFriends/isEnabled", bool)).booleanValue();
        this.AMF_HasRestrictions = ((Boolean) C2044B0.m3391c(this, "musicFriends/hasRestrictions", bool)).booleanValue();
        this.partialHashMatchLength = ((Number) new BagValueReader(this, "musicFriends/friendsDiscoveryMatchLength", 0).value()).intValue();
        this.AMF_FriendsDiscoveryInterval = ((Number) new BagValueReader(this, "musicFriends/friendsDiscoveryInterval", 0).value()).intValue();
        this.isAMF_FriendsDiscoveryEnabled = ((Boolean) C2044B0.m3391c(this, "musicFriends/friendsDiscoveryEnabled", bool)).booleanValue();
        this.financeAppBaseUrl = (String) C2519q.m4019a(this, "financeApp/baseUrl", "");
        this.receiptsUrl = (String) C2519q.m4019a(this, "commerce-ui-urls/purchase-history", "");
        this.invoiceReductionSrv = (String) C2519q.m4019a(this, "invoiceReductionSrv", "");
        this.countryCode = (String) C2519q.m4019a(this, "countryCode", "");
        this.timeSyncedLyricsUrl = (String) C2519q.m4019a(this, "musicSubscription/timeSyncedLyrics", "");
        this.staticLyricsUrl = (String) C2519q.m4019a(this, "musicSubscription/lyrics", "");
        this.isDefaultLyricsOnDisabled = ((Boolean) C2044B0.m3391c(this, "musicSubscription/lyricsOnByDefaultDisabled", bool)).booleanValue();
        this.lyricsShareSignaturePrefix = (String) C2519q.m4019a(this, "musicSubscription/lyricsSnippetShareSignaturePrefix", "");
        this.lyricsShareCharLimit = ((Number) new BagValueReader(this, "musicSubscription/lyricsSnippetMaxCharacters", 0).value()).intValue();
        this.lyricsLargerTextDefaultSetting = (String) C0051f.m132b(this, "musicSubscription/lyricsFeatureDefaults/largerTextDefaultSetting", null);
        this.lyricsTranslationsEnabledByDefault = ((Boolean) C2044B0.m3391c(this, "musicSubscription/lyricsFeatureDefaults/translationsEnabledByDefault", bool)).booleanValue();
        this.lyricsTransliterationsEnabledByDefault = ((Boolean) C2044B0.m3391c(this, "musicSubscription/lyricsFeatureDefaults/transliterationsEnabledByDefault", bool)).booleanValue();
        this.offlineLyricsTTL = (String) C2519q.m4019a(this, "musicSubscription/lyricsFeatureDefaults/offlineTTL", "");
        this.containsAndroidCommerceUrlsKey = new BagContainsKey(this, "androidCommerceUrls", false).getContainsKey();
        this.consumptionOnlyMode = new BagContainsKey(this, "googlePlayConsumptionOnly", false).getContainsKey();
        this.accountFlagsUrl = (String) C2519q.m4019a(this, "account-flags", "");
        this.isAppleTVAvailable = new BagContainsKey(this, "tv-app-enabled", false).getContainsKey();
        this.unsubscribedUpsellMarketingBaseUrl = (String) C2519q.m4019a(this, "marketing-item-media-api-realm-mappings/MUSIC", "");
        this.unsubscribedUpsellMarketingUrl = (String) C2519q.m4019a(this, "marketing-item-media-api-path", "");
        this.classicalExperienceEnabled = ((Boolean) C2044B0.m3391c(this, "musicCommon/classicalExperienceLinkEnabled", bool)).booleanValue();
        this.classicalExperienceAppBundleId = (String) C2519q.m4019a(this, "musicCommon/classicalExperienceAppInfo/bundleId", "");
        this.ratingWarningTitle = (String) C2519q.m4019a(this, "ratingWarningTitle", "");
        this.ratingWarningThreshold = ((Number) new BagValueReader(this, "ratingWarningThreshold", 0).value()).intValue();
        this.hasSignedActions = new BagContainsKey(this, "signed-actions", false).getContainsKey();
        C10085x c10085x = C10085x.f36819a;
        this.signedActions = (List) new BagValueReader(this, "fpdi-config/signed-actions", c10085x).value();
        this.isMliEnabled = ((Boolean) C2044B0.m3391c(this, "musicSubscription/mli/ismliEnabled", bool)).booleanValue();
        this.mliAppName = (String) C2519q.m4019a(this, "musicSubscription/mli/mliAppName", "");
        this.mliAllowedUrls = (List) new BagValueReader(this, "musicSubscription/mli/mliAuthDomains", c10085x).value();
        this.mliAppDomains = (List) new BagValueReader(this, "musicSubscription/mli/mliAppDomains", c10085x).value();
        this.mliDomainsToRedirectToBrowser = (List) new BagValueReader(this, "musicSubscription/mli/mliDomainsRedirectingToBrowser", c10085x).value();
        this.mliEntryUrl = (String) C2519q.m4019a(this, "musicSubscription/mli/mliActionUrls/mliAction", "");
        this.mliReviewMatchesUrl = (String) C2519q.m4019a(this, "musicSubscription/mli/mliActionUrls/mliReviewAction", "");
        this.mliReviewDays = ((Number) new BagValueReader(this, "musicSubscription/mli/mliReviewDurationInDays", 0).value()).intValue();
        this.mliBannerDays = ((Number) new BagValueReader(this, "musicSubscription/mli/mliInitialEntryDays", 0).value()).intValue();
        this.mliShowInitialBanner = ((Boolean) C2044B0.m3391c(this, "musicSubscription/mli/ismliEnabledForBubbleTips", bool)).booleanValue();
        this.mliKBArticleLink = (String) C2519q.m4019a(this, "musicSubscription/mli/mliKBArticleLink", "https://support.apple.com/118249");
        this.directAuthorizationCodeUrl = (String) C2519q.m4019a(this, "direct-authorization-code-url", DIRECT_AUTHORIZATION_CODE_URL);
        this.mliEntryBannerTitle = (String) C2519q.m4019a(this, "musicSubscription/mli/mliEntryBannerTitle", "");
        this.mliReviewDismissTitle = (String) C2519q.m4019a(this, "musicSubscription/mli/mliReviewDismissSubtitle", "");
        this.mliReviewDismissMessage = (String) C2519q.m4019a(this, "musicSubscription/mli/mliReviewDismissMessage", "");
        this.mliReviewDismissNegativeButton = (String) C2519q.m4019a(this, "musicSubscription/mli/mliReviewDismissButtonLeft", "");
        this.mliReviewDismissPositiveButton = (String) C2519q.m4019a(this, "musicSubscription/mli/mliReviewDismissButtonRight", "");
        this.mliEntrySettingsTitle = (String) C2519q.m4019a(this, "musicSubscription/mli/mliEntryPointText", "");
        this.mliEntrySettingsSummary = (String) C2519q.m4019a(this, "musicSubscription/mli/mliEntryPointTitle", "");
        this.mliReviewSettingsTitle = (String) C2519q.m4019a(this, "musicSubscription/mli/mliReviewCTA", "");
        this.mliReviewSettingsSummary = (String) C2519q.m4019a(this, "musicSubscription/mli/mliReviewTitle", "");
        this.mliProgressText = (String) C2519q.m4019a(this, "musicSubscription/mli/mliProgressText", "");
        this.redeemOfferUrl = new BagUrlReader(this, "androidCommerceUrls/redeemOffer", null).getValue();
        this.verifyEligibilityUrl = new BagUrlReader(this, VerifyEligibilityTask.BagKeys.VERIFY_ELIGIBILITY_URL, null).getValue();
        this.updateTokenUrl = new BagUrlReader(this, UpdateTokenTask.BagKeys.UPDATE_TOKEN_URL, null).getValue();
        this.musicOffersUrl = new BagUrlReader(this, "androidCommerceUrls/musicOffersUrl", null).getValue();
        this.changeSkuUrl = new BagUrlReader(this, "androidCommerceUrls/changeSkuUrl", null).getValue();
        this.deviceOffers = new BagUrlReader(this, "deviceOffers", null).getValue();
        this.subscriptionStatusRefreshIntervalInSeconds = ((Number) new BagValueReader(this, "subscription-status-refresh-interval-in-seconds", 86400).value()).intValue();
        this.redeemCodeSrvUrl = new BagUrlReader(this, "androidCommerceUrls/redeemCodeSrv", null).getValue();
        this.radioGroupingUrl = new BagUrlReader(this, "radioTab/grouping", null).getValue();
        this.affiliatesProcessRedirectUrl = (String) C0051f.m132b(this, "processRedirectUrl/endpoint", null);
        this.affiliatesWhitelistedQueryParams = (List) C0051f.m132b(this, "processRedirectUrl/whitelistedQueryParams", null);
        this.hatTokenRefreshInterval = ((Number) new BagValueReader(this, "token-refresh-call-interval-minutes", 0).value()).intValue();
        this.forgottenPasswordUrl = new BagUrlReader(this, "forgottenPassword", null).getValue();
        this.encryptedLicense = ((Boolean) C2044B0.m3391c(this, "encrypted-license", bool)).booleanValue();
        this.isAnthemEnabled = ((Boolean) C2044B0.m3391c(this, "musicCommon/intelligence/playlistEditAvailable", bool)).booleanValue();
        this.isPlaylistEditFeatureInBeta = ((Boolean) new BagValueReader(this, "musicCommon/intelligence/playlistEditBeta", Boolean.TRUE).value()).booleanValue();
        this.playlistEditRevisionStackMaxSize = ((Number) new BagValueReader(this, "musicCommon/intelligence/playlistEditRevisionStackMaxSize", Integer.valueOf(C13449BR.negativeOptionDrawable)).value()).intValue();
        this.isConcertsEnabled = ((Boolean) C2044B0.m3391c(this, "concert-tours-enabled", bool)).booleanValue();
        this.reportConcernUrl = (String) C0051f.m132b(this, "musicCommon/reportConcern/url", null);
        this.externalAppIntegrity = (Map) new BagValueReader(this, "externalAppIntegrity", C10086y.f36820a).value();
        this.storefrontHeaderSuffix = (String) C0051f.m132b(this, "storefront-header-suffix", null);
        this.mobileNetworkConstraints = (List) C0051f.m132b(this, "mobile-network-constraints", null);
        this.reportConcernDictionary = (Map) C0051f.m132b(this, "musicCommon/reportConcern", null);
        this.disabledQuickActionsDictionary = (List) C0051f.m132b(this, "musicCommon/intelligence/playlistEditDisabledQuickActions", null);
        this.isMusicChannelsSubscriptionEnabled = ((Boolean) C2044B0.m3391c(this, "music-channel-subscriptions/enabled", bool)).booleanValue();
        this.musicChannelsFetchEndOffsetInSeconds = ((Number) new BagValueReader(this, "music-channel-subscriptions/fetch-end-offset-seconds", -1).value()).intValue();
        this.musicChannelsFetchStartOffsetInSeconds = ((Number) new BagValueReader(this, "music-channel-subscriptions/fetch-start-offset-seconds", -1).value()).intValue();
        this.musicChannelsMaxChannelSubscriptions = ((Number) new BagValueReader(this, "music-channel-subscriptions/max-channel-subscriptions", -1).value()).intValue();
        this.pushRegisterUrl = new BagUrlReader(this, "push-notifications/register-success", null).getValue();
        this.pushEnvironment = (String) C2519q.m4019a(this, "push-notifications/environment", "");
        this.pushAllowExplicitUrl = new BagUrlReader(this, "push-notification-allowexplicit", null).getValue();
        this.pushMusicEnableUrl = new BagUrlReader(this, "push-notification-music-enable", null).getValue();
    }

    public final int getAMF_FriendsDiscoveryInterval() {
        return this.AMF_FriendsDiscoveryInterval;
    }

    public final boolean getAMF_HasRestrictions() {
        return this.AMF_HasRestrictions;
    }

    public final String getAccountFlagsUrl() {
        return this.accountFlagsUrl;
    }

    public final String getAffiliatesProcessRedirectUrl() {
        return this.affiliatesProcessRedirectUrl;
    }

    public final List<String> getAffiliatesWhitelistedQueryParams() {
        return this.affiliatesWhitelistedQueryParams;
    }

    public final Bag getBag() {
        return this.bag;
    }

    public final String getBookkeeperGetAllUrl() {
        return this.bookkeeperGetAllUrl;
    }

    public final String getBookkeeperGetUrl() {
        return this.bookkeeperGetUrl;
    }

    public final String getBookkeeperPutUrl() {
        return this.bookkeeperPutUrl;
    }

    public final String getBookkeeperSyncUrl() {
        return this.bookkeeperSyncUrl;
    }

    public final Uri getChangeSkuUrl() {
        return this.changeSkuUrl;
    }

    public final String getClassicalExperienceAppBundleId() {
        return this.classicalExperienceAppBundleId;
    }

    public final boolean getClassicalExperienceEnabled() {
        return this.classicalExperienceEnabled;
    }

    public final boolean getConsumptionOnlyMode() {
        return this.consumptionOnlyMode;
    }

    public final boolean getContainsAndroidCommerceUrlsKey() {
        return this.containsAndroidCommerceUrlsKey;
    }

    public final boolean getContainsRadioKey() {
        return this.containsRadioKey;
    }

    public final boolean getContainsRadioTabHeroKey() {
        return this.containsRadioTabHeroKey;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final Uri getDeviceOffers() {
        return this.deviceOffers;
    }

    public final String getDirectAuthorizationCodeUrl() {
        return this.directAuthorizationCodeUrl;
    }

    public final List<String> getDisabledQuickActionsDictionary() {
        return this.disabledQuickActionsDictionary;
    }

    public final boolean getEncryptedLicense() {
        return this.encryptedLicense;
    }

    public final String getExplicitBadgeTreatment() {
        return this.explicitBadgeTreatment;
    }

    public final Map<String, Object> getExternalAppIntegrity() {
        return this.externalAppIntegrity;
    }

    public final String getFetchMetaDataUrl() {
        return this.fetchMetaDataUrl;
    }

    public final String getFinanceAppBaseUrl() {
        return this.financeAppBaseUrl;
    }

    public final Uri getForgottenPasswordUrl() {
        return this.forgottenPasswordUrl;
    }

    public final String getFpsCertUrl() {
        return this.fpsCertUrl;
    }

    public final boolean getHasConnectRestrictions() {
        return this.hasConnectRestrictions;
    }

    public final boolean getHasSignedActions() {
        return this.hasSignedActions;
    }

    public final int getHatTokenRefreshInterval() {
        return this.hatTokenRefreshInterval;
    }

    public final String getHlsPrefetchKeyUrl() {
        return this.hlsPrefetchKeyUrl;
    }

    public final String getHlsServerUrl() {
        return this.hlsServerUrl;
    }

    public final String getInvoiceReductionSrv() {
        return this.invoiceReductionSrv;
    }

    public final String getLikeEventUrl() {
        return this.likeEventUrl;
    }

    public final String getLyricsLargerTextDefaultSetting() {
        return this.lyricsLargerTextDefaultSetting;
    }

    public final int getLyricsShareCharLimit() {
        return this.lyricsShareCharLimit;
    }

    public final String getLyricsShareSignaturePrefix() {
        return this.lyricsShareSignaturePrefix;
    }

    public final boolean getLyricsTranslationsEnabledByDefault() {
        return this.lyricsTranslationsEnabledByDefault;
    }

    public final boolean getLyricsTransliterationsEnabledByDefault() {
        return this.lyricsTransliterationsEnabledByDefault;
    }

    public final String getMediaApiBrowseDomain() {
        return this.mediaApiBrowseDomain;
    }

    public final String getMediaApiCatalogDomain() {
        return this.mediaApiCatalogDomain;
    }

    public final String getMediaApiConcertsHubDomain() {
        return this.mediaApiConcertsHubDomain;
    }

    public final String getMediaApiDefaultDomain() {
        return this.mediaApiDefaultDomain;
    }

    public final String getMediaApiIntelligentPlaylistEdit() {
        return this.mediaApiIntelligentPlaylistEdit;
    }

    public final String getMediaApiLibraryDomain() {
        return this.mediaApiLibraryDomain;
    }

    public final String getMediaApiListenNowDomain() {
        return this.mediaApiListenNowDomain;
    }

    public final String getMediaApiRadioDomain() {
        return this.mediaApiRadioDomain;
    }

    public final String getMediaApiSearchDomain() {
        return this.mediaApiSearchDomain;
    }

    public final String getMediaApiSearchHintsDomain() {
        return this.mediaApiSearchHintsDomain;
    }

    public final String getMediaApiSearchLandingDomain() {
        return this.mediaApiSearchLandingDomain;
    }

    public final String getMediaApiSearchQueryDomain() {
        return this.mediaApiSearchQueryDomain;
    }

    public final String getMediaApiSocialDomain() {
        return this.mediaApiSocialDomain;
    }

    public final List<String> getMliAllowedUrls() {
        return this.mliAllowedUrls;
    }

    public final List<String> getMliAppDomains() {
        return this.mliAppDomains;
    }

    public final int getMliBannerDays() {
        return this.mliBannerDays;
    }

    public final List<String> getMliDomainsToRedirectToBrowser() {
        return this.mliDomainsToRedirectToBrowser;
    }

    public final String getMliEntryBannerTitle() {
        return this.mliEntryBannerTitle;
    }

    public final String getMliEntrySettingsSummary() {
        return this.mliEntrySettingsSummary;
    }

    public final String getMliEntrySettingsTitle() {
        return this.mliEntrySettingsTitle;
    }

    public final String getMliEntryUrl() {
        return this.mliEntryUrl;
    }

    public final String getMliKBArticleLink() {
        return this.mliKBArticleLink;
    }

    public final String getMliProgressText() {
        return this.mliProgressText;
    }

    public final int getMliReviewDays() {
        return this.mliReviewDays;
    }

    public final String getMliReviewDismissMessage() {
        return this.mliReviewDismissMessage;
    }

    public final String getMliReviewDismissNegativeButton() {
        return this.mliReviewDismissNegativeButton;
    }

    public final String getMliReviewDismissPositiveButton() {
        return this.mliReviewDismissPositiveButton;
    }

    public final String getMliReviewDismissTitle() {
        return this.mliReviewDismissTitle;
    }

    public final String getMliReviewMatchesUrl() {
        return this.mliReviewMatchesUrl;
    }

    public final String getMliReviewSettingsSummary() {
        return this.mliReviewSettingsSummary;
    }

    public final String getMliReviewSettingsTitle() {
        return this.mliReviewSettingsTitle;
    }

    public final boolean getMliShowInitialBanner() {
        return this.mliShowInitialBanner;
    }

    public final List<Map<String, Object>> getMobileNetworkConstraints() {
        return this.mobileNetworkConstraints;
    }

    public final int getMusicChannelsFetchEndOffsetInSeconds() {
        return this.musicChannelsFetchEndOffsetInSeconds;
    }

    public final int getMusicChannelsFetchStartOffsetInSeconds() {
        return this.musicChannelsFetchStartOffsetInSeconds;
    }

    public final int getMusicChannelsMaxChannelSubscriptions() {
        return this.musicChannelsMaxChannelSubscriptions;
    }

    public final Uri getMusicOffersUrl() {
        return this.musicOffersUrl;
    }

    public final String getOfflineLyricsTTL() {
        return this.offlineLyricsTTL;
    }

    public final int getPartialHashMatchLength() {
        return this.partialHashMatchLength;
    }

    public final boolean getPlayActivityPostAllPlayStarts() {
        return this.playActivityPostAllPlayStarts;
    }

    public final int getPlayActivityPostFrequency() {
        return this.playActivityPostFrequency;
    }

    public final String getPlayActivityPostURL() {
        return this.playActivityPostURL;
    }

    public final int getPlaylistEditRevisionStackMaxSize() {
        return this.playlistEditRevisionStackMaxSize;
    }

    public final Uri getPushAllowExplicitUrl() {
        return this.pushAllowExplicitUrl;
    }

    public final String getPushEnvironment() {
        return this.pushEnvironment;
    }

    public final Uri getPushMusicEnableUrl() {
        return this.pushMusicEnableUrl;
    }

    public final Uri getPushRegisterUrl() {
        return this.pushRegisterUrl;
    }

    public final String getRadioBaseUrl() {
        return this.radioBaseUrl;
    }

    public final Uri getRadioGroupingUrl() {
        return this.radioGroupingUrl;
    }

    public final int getRatingWarningThreshold() {
        return this.ratingWarningThreshold;
    }

    public final String getRatingWarningTitle() {
        return this.ratingWarningTitle;
    }

    public final String getReceiptsUrl() {
        return this.receiptsUrl;
    }

    public final Uri getRedeemCodeSrvUrl() {
        return this.redeemCodeSrvUrl;
    }

    public final Uri getRedeemOfferUrl() {
        return this.redeemOfferUrl;
    }

    public final List<Map<String, Object>> getReportConcernCategories(String concernTypeKey) {
        C19981l.m26525g(concernTypeKey, "concernTypeKey");
        Map<String, Object> map = this.reportConcernDictionary;
        Object obj = map != null ? map.get(concernTypeKey) : null;
        if (obj instanceof List) {
            return (List) obj;
        }
        return null;
    }

    public final String getReportConcernUrl() {
        return this.reportConcernUrl;
    }

    public final int getSearchResultsLimit() {
        return this.searchResultsLimit;
    }

    public final int getSearchResultsParseCount() {
        return this.searchResultsParseCount;
    }

    public final int getSearchSocialResultLimit() {
        return this.searchSocialResultLimit;
    }

    public final int getSearchSuggestionsLimit() {
        return this.searchSuggestionsLimit;
    }

    public final int getSearchSuggestionsTermsLimit() {
        return this.searchSuggestionsTermsLimit;
    }

    public final int getSearchSuggestionsTopResultsLimit() {
        return this.searchSuggestionsTopResultsLimit;
    }

    public final List<Map<String, Object>> getSignedActions() {
        return this.signedActions;
    }

    public final String getStaticLyricsUrl() {
        return this.staticLyricsUrl;
    }

    public final String getStoreFrontId() {
        return this.storeFrontId;
    }

    public final String getStoreFrontLanguage() {
        return this.storeFrontLanguage;
    }

    public final String getStoreVersionCode() {
        return this.storeVersionCode;
    }

    public final String getStorefrontHeaderSuffix() {
        return this.storefrontHeaderSuffix;
    }

    public final String getStudentVerificationURL() {
        return this.studentVerificationURL;
    }

    public final int getSubscriptionStatusRefreshIntervalInSeconds() {
        return this.subscriptionStatusRefreshIntervalInSeconds;
    }

    public final String getTimeSyncedLyricsUrl() {
        return this.timeSyncedLyricsUrl;
    }

    public final String getToString() {
        return this.toString;
    }

    public final String getUnsubscribedUpsellMarketingBaseUrl() {
        return this.unsubscribedUpsellMarketingBaseUrl;
    }

    public final String getUnsubscribedUpsellMarketingUrl() {
        return this.unsubscribedUpsellMarketingUrl;
    }

    public final Uri getUpdateTokenUrl() {
        return this.updateTokenUrl;
    }

    public final Uri getUrlFromBagKey(String key) {
        C19981l.m26525g(key, "key");
        return new BagUrlReader(this, key, null).getValue();
    }

    public final Uri getVerifyEligibilityUrl() {
        return this.verifyEligibilityUrl;
    }

    public final boolean hasBeats1() {
        return this.containsRadioKey && this.containsRadioTabHeroKey;
    }

    /* JADX INFO: renamed from: isAMFEnabled, reason: from getter */
    public final boolean getIsAMFEnabled() {
        return this.isAMFEnabled;
    }

    /* JADX INFO: renamed from: isAMF_FriendsDiscoveryEnabled, reason: from getter */
    public final boolean getIsAMF_FriendsDiscoveryEnabled() {
        return this.isAMF_FriendsDiscoveryEnabled;
    }

    /* JADX INFO: renamed from: isAnthemEnabled, reason: from getter */
    public final boolean getIsAnthemEnabled() {
        return this.isAnthemEnabled;
    }

    /* JADX INFO: renamed from: isAppleTVAvailable, reason: from getter */
    public final boolean getIsAppleTVAvailable() {
        return this.isAppleTVAvailable;
    }

    /* JADX INFO: renamed from: isConcertsEnabled, reason: from getter */
    public final boolean getIsConcertsEnabled() {
        return this.isConcertsEnabled;
    }

    /* JADX INFO: renamed from: isConnectEnabled, reason: from getter */
    public final boolean getIsConnectEnabled() {
        return this.isConnectEnabled;
    }

    public final boolean isDefaultLyricsOn() {
        return !this.isDefaultLyricsOnDisabled;
    }

    /* JADX INFO: renamed from: isDefaultLyricsOnDisabled, reason: from getter */
    public final boolean getIsDefaultLyricsOnDisabled() {
        return this.isDefaultLyricsOnDisabled;
    }

    public final boolean isEnhancedAudioEnabled() {
        return this.hlsServerUrl.length() > 0 || this.hlsPrefetchKeyUrl.length() > 0;
    }

    /* JADX INFO: renamed from: isExplicitAgeVerificationRequired, reason: from getter */
    public final boolean getIsExplicitAgeVerificationRequired() {
        return this.isExplicitAgeVerificationRequired;
    }

    /* JADX INFO: renamed from: isExplicitOffCountryFlag, reason: from getter */
    public final boolean getIsExplicitOffCountryFlag() {
        return this.isExplicitOffCountryFlag;
    }

    public final boolean isInvoiceSettingsEnabled() {
        return this.invoiceReductionSrv.length() > 0;
    }

    /* JADX INFO: renamed from: isMliEnabled, reason: from getter */
    public final boolean getIsMliEnabled() {
        return this.isMliEnabled;
    }

    public final boolean isMliEnabledServerSide() {
        return this.isMliEnabled;
    }

    /* JADX INFO: renamed from: isMusicChannelsSubscriptionEnabled, reason: from getter */
    public final boolean getIsMusicChannelsSubscriptionEnabled() {
        return this.isMusicChannelsSubscriptionEnabled;
    }

    /* JADX INFO: renamed from: isNaturalLanguageAvailable, reason: from getter */
    public final boolean getIsNaturalLanguageAvailable() {
        return this.isNaturalLanguageAvailable;
    }

    public final boolean isPanamaEnabledServerSide() {
        return this.containsAndroidCommerceUrlsKey;
    }

    /* JADX INFO: renamed from: isPlaylistEditFeatureInBeta, reason: from getter */
    public final boolean getIsPlaylistEditFeatureInBeta() {
        return this.isPlaylistEditFeatureInBeta;
    }

    public final boolean isReceiptsEnabled() {
        return this.receiptsUrl.length() > 0;
    }

    /* JADX INFO: renamed from: isReplayInAppWebViewEnabled, reason: from getter */
    public final boolean getIsReplayInAppWebViewEnabled() {
        return this.isReplayInAppWebViewEnabled;
    }

    /* JADX INFO: renamed from: isReportAConcernEnabled, reason: from getter */
    public final boolean getIsReportAConcernEnabled() {
        return this.isReportAConcernEnabled;
    }

    /* JADX INFO: renamed from: isResourceCacheEnabled, reason: from getter */
    public final boolean getIsResourceCacheEnabled() {
        return this.isResourceCacheEnabled;
    }

    /* JADX INFO: renamed from: isSearchLyricsEnabled, reason: from getter */
    public final boolean getIsSearchLyricsEnabled() {
        return this.isSearchLyricsEnabled;
    }

    /* JADX INFO: renamed from: isVideoSupported, reason: from getter */
    public final boolean getIsVideoSupported() {
        return this.isVideoSupported;
    }

    public final void setToString(String str) {
        C19981l.m26525g(str, "<set-?>");
        this.toString = str;
    }

    @InterfaceC8527d
    public static /* synthetic */ void getReportConcernUrl$annotations() {
    }
}
