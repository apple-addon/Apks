package com.apple.android.music.mediaapi.models;

import ai.C8535l;
import ai.EnumC8536m;
import ai.InterfaceC8534k;
import android.os.Bundle;
import bi.C10075n;
import bi.C10086y;
import com.apple.android.music.mediaapi.models.internals.Artwork;
import com.apple.android.music.mediaapi.models.internals.Attributes;
import com.apple.android.music.mediaapi.models.internals.Attributes$$serializer;
import com.apple.android.music.mediaapi.models.internals.ContentRating;
import com.apple.android.music.mediaapi.models.internals.Display;
import com.apple.android.music.mediaapi.models.internals.EditorialCard;
import com.apple.android.music.mediaapi.models.internals.EditorialVideo;
import com.apple.android.music.mediaapi.models.internals.Gradient;
import com.apple.android.music.mediaapi.models.internals.ItemLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.LibraryAttributes$$serializer;
import com.apple.android.music.mediaapi.models.internals.Meta;
import com.apple.android.music.mediaapi.models.internals.Meta$$serializer;
import com.apple.android.music.mediaapi.models.internals.Metrics;
import com.apple.android.music.mediaapi.models.internals.Offer;
import com.apple.android.music.mediaapi.models.internals.OfferKt;
import com.apple.android.music.mediaapi.models.internals.PlayParams;
import com.apple.android.music.mediaapi.models.internals.PlaylistLibraryAttributes;
import com.apple.android.music.mediaapi.models.internals.Reason;
import com.apple.android.music.mediaapi.models.internals.Relationship;
import com.apple.android.music.mediaapi.models.internals.RelationshipMapSerializer;
import com.apple.android.music.mediaapi.models.internals.Title;
import com.apple.android.music.mediaapi.repository.MediaApiRepositoryHolder;
import com.apple.android.music.model.ArtworkVariantType;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.ContentTypeAware;
import com.apple.android.music.model.SocialProfileStatus;
import com.apple.android.music.playback.model.GetTracksResponseConstants;
import com.google.android.exoplayer2.C16311C;
import dk.InterfaceC18177e;
import fk.C18521J;
import fk.C18551h;
import fk.C18558k0;
import fk.C18566o0;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1732w;
import p388Sa.C5803h;
import p569bk.C10094f;
import p569bk.InterfaceC10091c;
import p569bk.InterfaceC10093e;
import p569bk.InterfaceC10096h;
import p627ek.InterfaceC18339b;
import p871s9.InterfaceC23131b;
import vi.InterfaceC23815d;
import vi.InterfaceC23818g;
import vi.InterfaceC23822k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC10093e
@Metadata(m26486d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b8\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u0000 Õ\u00012\u00020\u00012\u00020\u0002:\u0002Õ\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004Bµ\u0001\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0016\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u0003\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0011\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b!\u0010\"J\u0011\u0010#\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b#\u0010\"J\u000f\u0010$\u001a\u00020\u0005H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020'2\u0006\u0010&\u001a\u00020 H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0016H\u0016¢\u0006\u0004\b*\u0010+J\u0011\u0010,\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b,\u0010-J\u0011\u0010.\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b.\u0010-J\u0011\u0010/\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b/\u0010-J\u000f\u00101\u001a\u000200H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b3\u0010-J\u0013\u00105\u001a\b\u0012\u0004\u0012\u00020\u000704¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b7\u0010-J\u0015\u00108\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u000104¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b:\u0010-J\u000f\u0010;\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b;\u0010-J\u000f\u0010<\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b<\u0010-J\u000f\u0010=\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b=\u0010-J\r\u0010>\u001a\u00020\u0016¢\u0006\u0004\b>\u0010+J\u000f\u0010?\u001a\u00020\u0016H\u0016¢\u0006\u0004\b?\u0010+J\u000f\u0010@\u001a\u00020\u0016H\u0016¢\u0006\u0004\b@\u0010+J\u000f\u0010B\u001a\u0004\u0018\u00010A¢\u0006\u0004\bB\u0010CJ\u001b\u0010E\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020D\u0018\u00010\u000e¢\u0006\u0004\bE\u0010FJ\u0015\u0010I\u001a\u00020\u00162\u0006\u0010H\u001a\u00020G¢\u0006\u0004\bI\u0010JJ\u0017\u0010L\u001a\u0004\u0018\u00010K2\u0006\u0010H\u001a\u00020G¢\u0006\u0004\bL\u0010MJ\u0017\u0010O\u001a\u0004\u0018\u00010N2\u0006\u0010H\u001a\u00020G¢\u0006\u0004\bO\u0010PJ\u0015\u0010R\u001a\u00020\u00162\u0006\u0010H\u001a\u00020Q¢\u0006\u0004\bR\u0010SJ!\u0010U\u001a\u0004\u0018\u00010N2\u0006\u0010H\u001a\u00020Q2\b\b\u0002\u0010T\u001a\u00020\u0016¢\u0006\u0004\bU\u0010VJ\r\u0010W\u001a\u00020\u0016¢\u0006\u0004\bW\u0010+J\u0019\u0010X\u001a\u0004\u0018\u00010N2\b\b\u0002\u0010T\u001a\u00020\u0016¢\u0006\u0004\bX\u0010YJ!\u0010[\u001a\u0004\u0018\u00010\u00072\u0006\u0010H\u001a\u00020Q2\b\b\u0002\u0010Z\u001a\u00020\u0016¢\u0006\u0004\b[\u0010\\J!\u0010^\u001a\u0004\u0018\u00010\u00072\u0006\u0010H\u001a\u00020Q2\b\b\u0002\u0010]\u001a\u00020\u0016¢\u0006\u0004\b^\u0010\\J!\u0010a\u001a\u0004\u0018\u00010`2\u0006\u0010H\u001a\u00020Q2\b\b\u0002\u0010_\u001a\u00020\u0016¢\u0006\u0004\ba\u0010bJ'\u0010d\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u0001042\u0006\u0010H\u001a\u00020Q2\b\b\u0002\u0010c\u001a\u00020\u0016¢\u0006\u0004\bd\u0010eJ\u0011\u0010f\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\bf\u0010-J\u0011\u0010g\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\bg\u0010-J\u000f\u0010h\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\bh\u0010-J\r\u0010i\u001a\u00020\u0016¢\u0006\u0004\bi\u0010+J\r\u0010j\u001a\u00020\u0016¢\u0006\u0004\bj\u0010+J\r\u0010k\u001a\u00020 ¢\u0006\u0004\bk\u0010lJ\u0011\u0010m\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\bm\u0010-J\u000f\u0010n\u001a\u00020\u0016H\u0016¢\u0006\u0004\bn\u0010+J\u0017\u0010o\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\u0007H\u0016¢\u0006\u0004\bo\u0010pJ\u000f\u0010q\u001a\u00020\u0016H\u0016¢\u0006\u0004\bq\u0010+J\u000f\u0010r\u001a\u00020\u0016H\u0016¢\u0006\u0004\br\u0010+J\u000f\u0010s\u001a\u00020\u0016H\u0016¢\u0006\u0004\bs\u0010+J\u000f\u0010t\u001a\u00020\u0005H\u0016¢\u0006\u0004\bt\u0010%J\u000f\u0010u\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\bu\u0010-J\u0019\u0010w\u001a\u000e\u0012\u0004\u0012\u00020v\u0012\u0004\u0012\u00020\u00070\u000e¢\u0006\u0004\bw\u0010FJ\u001a\u0010y\u001a\u00020\u00162\b\u0010x\u001a\u0004\u0018\u00010DH\u0096\u0002¢\u0006\u0004\by\u0010zJ\u000f\u0010{\u001a\u00020\u0005H&¢\u0006\u0004\b{\u0010%J\u001e\u0010\u007f\u001a\u0004\u0018\u00010~2\n\b\u0002\u0010}\u001a\u0004\u0018\u00010|H\u0016¢\u0006\u0005\b\u007f\u0010\u0080\u0001J%\u0010\u007f\u001a\u0004\u0018\u00010~2\b\u0010}\u001a\u0004\u0018\u00010|2\u0007\u0010\u0081\u0001\u001a\u00020\u0016H&¢\u0006\u0005\b\u007f\u0010\u0082\u0001J\u0013\u0010\u0083\u0001\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0005\b\u0083\u0001\u0010-J\u0013\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0005\b\u0084\u0001\u0010-J\u0011\u0010\u0085\u0001\u001a\u00020\u0016H\u0016¢\u0006\u0005\b\u0085\u0001\u0010+J\u0011\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u0007¢\u0006\u0005\b\u0086\u0001\u0010-J8\u0010y\u001a\u00020\u0016*\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\u0014\u0010x\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eH\u0004¢\u0006\u0005\by\u0010\u0087\u0001J\u0013\u0010\u0088\u0001\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0005\b\u0088\u0001\u0010-J\u0013\u0010\u0089\u0001\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0005\b\u0089\u0001\u0010-J\u001b\u0010\u008b\u0001\u001a\u00020'2\u0007\u0010\u008a\u0001\u001a\u00020\u0007H\u0016¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J\u001b\u0010\u008e\u0001\u001a\u00020'2\u0007\u0010\u008d\u0001\u001a\u00020\u0007H\u0016¢\u0006\u0006\b\u008e\u0001\u0010\u008c\u0001J\u000f\u0010\u008f\u0001\u001a\u00020\u0016¢\u0006\u0005\b\u008f\u0001\u0010+J\u0014\u0010\u0090\u0001\u001a\u0004\u0018\u00010NH\u0002¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J\u0013\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u0000H\u0002¢\u0006\u0005\b\u0092\u0001\u0010\u001fJ/\u0010\u0098\u0001\u001a\u00020'2\u0007\u0010\u0093\u0001\u001a\u00020\u00002\b\u0010\u0095\u0001\u001a\u00030\u0094\u00012\b\u0010\u0097\u0001\u001a\u00030\u0096\u0001H\u0007¢\u0006\u0006\b\u0098\u0001\u0010\u0099\u0001R/\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u001d\n\u0005\b\b\u0010\u009a\u0001\u0012\u0005\b\u009d\u0001\u0010\u0004\u001a\u0005\b\u009b\u0001\u0010-\"\u0006\b\u009c\u0001\u0010\u008c\u0001R/\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u001d\n\u0005\b\t\u0010\u009a\u0001\u0012\u0005\b \u0001\u0010\u0004\u001a\u0005\b\u009e\u0001\u0010-\"\u0006\b\u009f\u0001\u0010\u008c\u0001R/\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u001d\n\u0005\b\n\u0010\u009a\u0001\u0012\u0005\b£\u0001\u0010\u0004\u001a\u0005\b¡\u0001\u0010-\"\u0006\b¢\u0001\u0010\u008c\u0001R/\u0010\u000b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u001d\n\u0005\b\u000b\u0010\u009a\u0001\u0012\u0005\b¦\u0001\u0010\u0004\u001a\u0005\b¤\u0001\u0010-\"\u0006\b¥\u0001\u0010\u008c\u0001R0\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u001e\n\u0005\b\r\u0010§\u0001\u0012\u0005\b¬\u0001\u0010\u0004\u001a\u0006\b¨\u0001\u0010©\u0001\"\u0006\bª\u0001\u0010«\u0001R;\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u001d\n\u0005\b\u0010\u0010\u00ad\u0001\u0012\u0005\b±\u0001\u0010\u0004\u001a\u0005\b®\u0001\u0010F\"\u0006\b¯\u0001\u0010°\u0001R;\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u001d\n\u0005\b\u0011\u0010\u00ad\u0001\u0012\u0005\b´\u0001\u0010\u0004\u001a\u0005\b²\u0001\u0010F\"\u0006\b³\u0001\u0010°\u0001R0\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u001e\n\u0005\b\u0013\u0010µ\u0001\u0012\u0005\bº\u0001\u0010\u0004\u001a\u0006\b¶\u0001\u0010·\u0001\"\u0006\b¸\u0001\u0010¹\u0001R0\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u001e\n\u0005\b\u0015\u0010»\u0001\u0012\u0005\bÀ\u0001\u0010\u0004\u001a\u0006\b¼\u0001\u0010½\u0001\"\u0006\b¾\u0001\u0010¿\u0001R0\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u001e\n\u0005\b\u0017\u0010Á\u0001\u0012\u0005\bÆ\u0001\u0010\u0004\u001a\u0006\bÂ\u0001\u0010Ã\u0001\"\u0006\bÄ\u0001\u0010Å\u0001R(\u0010\u0018\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0018\u0010Á\u0001\u001a\u0005\b\u0018\u0010Ã\u0001\"\u0006\bÇ\u0001\u0010Å\u0001R(\u0010\u0019\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\b\u0019\u0010\u009a\u0001\u001a\u0005\bÈ\u0001\u0010-\"\u0006\bÉ\u0001\u0010\u008c\u0001R)\u0010\u001a\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u001a\u0010Ê\u0001\u001a\u0006\bË\u0001\u0010Ì\u0001\"\u0006\bÍ\u0001\u0010Î\u0001R)\u0010Ð\u0001\u001a\u0005\u0018\u00010Ï\u00018\u0016X\u0097\u0004¢\u0006\u0017\n\u0006\bÐ\u0001\u0010Ñ\u0001\u0012\u0005\bÔ\u0001\u0010\u0004\u001a\u0006\bÒ\u0001\u0010Ó\u0001¨\u0006Ö\u0001"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/MediaEntity;", "Ljava/io/Serializable;", "Lcom/apple/android/music/model/ContentTypeAware;", "<init>", "()V", "", "seen0", "", "id", "type", "href", "next", "Lcom/apple/android/music/mediaapi/models/internals/Attributes;", "attributes", "", "Lcom/apple/android/music/mediaapi/models/internals/Relationship;", "relationships", "views", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "meta", "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "libraryAttributes", "", "continuousPlayback", "isFromLibrary", "searchPrefix", "associatedMonth", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/apple/android/music/mediaapi/models/internals/Attributes;Ljava/util/Map;Ljava/util/Map;Lcom/apple/android/music/mediaapi/models/internals/Meta;Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;Lfk/k0;)V", "shallowCopy", "()Lcom/apple/android/music/mediaapi/models/MediaEntity;", "", "getPersistentId", "()Ljava/lang/Long;", "getCollectionPersistentId", "getPositionInPlaylist", "()I", "pid", "", "setPersistentId", "(J)V", "isAvailable", "()Z", "getTitle", "()Ljava/lang/String;", "getShortName", "getUrl", "", "getImageAspectRatio", "()F", "getArtworkBGColor", "", "getArtworkJoeColors", "()[Ljava/lang/String;", "getImageUrl", "getEditorialContent", "()[Lcom/apple/android/music/mediaapi/models/MediaEntity;", "getEditorialContentRecommendationId", "getUniversalCloudLibraryId", "getCloudId", "getExplanation", "hasGradient", "isExplicit", "isPublic", "Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;", "getEditorialCard", "()Lcom/apple/android/music/mediaapi/models/internals/EditorialCard;", "", "getEditorialVideos", "()Ljava/util/Map;", "Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;", GetTracksResponseConstants.RESPONSE_KEY_TRACK_ASSETS_FLAVOR, "hasEditorialVideo", "(Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;)Z", "Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;", "getEditorialVideo", "(Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;)Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo;", "Lcom/apple/android/music/mediaapi/models/internals/Artwork;", "getEditorialVideoPreviewFrameArtwork", "(Lcom/apple/android/music/mediaapi/models/internals/EditorialVideo$Flavor;)Lcom/apple/android/music/mediaapi/models/internals/Artwork;", "Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;", "hasEditorialArtwork", "(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;)Z", "fallbackToImage", "getEditorialArtwork", "(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;Z)Lcom/apple/android/music/mediaapi/models/internals/Artwork;", "hasUber", "getUberArtwork", "(Z)Lcom/apple/android/music/mediaapi/models/internals/Artwork;", "fallbackToImageUrl", "getEditorialArtworkImageUrl", "(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;Z)Ljava/lang/String;", "fallbackToArtworkBGColor", "getEditorialArtworkBGColor", "fallbackToArtworkGradient", "Lcom/apple/android/music/mediaapi/models/internals/Gradient;", "getEditorialArtworkGradient", "(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;Z)Lcom/apple/android/music/mediaapi/models/internals/Gradient;", "fallbackToArtworkTextGradient", "getEditorialArtworkTextGradient", "(Lcom/apple/android/music/mediaapi/models/internals/Artwork$EditorialFlavor;Z)[Ljava/lang/String;", "getRecommendationId", "getKind", "getAction", "isPopular", "isFavorite", "playlistItemPersistentId", "()J", "catalogId", "isVideo", "shouldMergeRelationship", "(Ljava/lang/String;)Z", "isSmart", "isSmartGenius", "isFolder", "hashCode", "getFetchableArtworkToken", "Lcom/apple/android/music/model/ArtworkVariantType;", "getAllArtworkTokens", "other", "equals", "(Ljava/lang/Object;)Z", "getContentType", "Landroid/os/Bundle;", "extras", "Lcom/apple/android/music/model/CollectionItemView;", "toCollectionItemView", "(Landroid/os/Bundle;)Lcom/apple/android/music/model/CollectionItemView;", "shouldMapRelationship", "(Landroid/os/Bundle;Z)Lcom/apple/android/music/model/CollectionItemView;", "getSubtitle", "getDescription", "adjustLibrarySource", "getEditorialTitle", "(Ljava/util/Map;Ljava/util/Map;)Z", "getItemUUID", "getPositionUUID", "itemUUID", "setItemUUID", "(Ljava/lang/String;)V", "positionUUID", "setPositionUUID", "isUserCreatedPlaylist", "getArtwork", "()Lcom/apple/android/music/mediaapi/models/internals/Artwork;", "getCatalogContent", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "write$Self", "(Lcom/apple/android/music/mediaapi/models/MediaEntity;Lek/b;Ldk/e;)V", "Ljava/lang/String;", "getId", "setId", "getId$annotations", "getType", "setType", "getType$annotations", "getHref", "setHref", "getHref$annotations", "getNext", "setNext", "getNext$annotations", "Lcom/apple/android/music/mediaapi/models/internals/Attributes;", "getAttributes", "()Lcom/apple/android/music/mediaapi/models/internals/Attributes;", "setAttributes", "(Lcom/apple/android/music/mediaapi/models/internals/Attributes;)V", "getAttributes$annotations", "Ljava/util/Map;", "getRelationships", "setRelationships", "(Ljava/util/Map;)V", "getRelationships$annotations", "getViews", "setViews", "getViews$annotations", "Lcom/apple/android/music/mediaapi/models/internals/Meta;", "getMeta", "()Lcom/apple/android/music/mediaapi/models/internals/Meta;", "setMeta", "(Lcom/apple/android/music/mediaapi/models/internals/Meta;)V", "getMeta$annotations", "Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "getLibraryAttributes", "()Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;", "setLibraryAttributes", "(Lcom/apple/android/music/mediaapi/models/internals/LibraryAttributes;)V", "getLibraryAttributes$annotations", "Ljava/lang/Boolean;", "getContinuousPlayback", "()Ljava/lang/Boolean;", "setContinuousPlayback", "(Ljava/lang/Boolean;)V", "getContinuousPlayback$annotations", "setFromLibrary", "getSearchPrefix", "setSearchPrefix", "Ljava/lang/Integer;", "getAssociatedMonth", "()Ljava/lang/Integer;", "setAssociatedMonth", "(Ljava/lang/Integer;)V", "Lcom/apple/android/music/model/SocialProfileStatus;", "socialProfileFollowStatus", "Lcom/apple/android/music/model/SocialProfileStatus;", "getSocialProfileFollowStatus", "()Lcom/apple/android/music/model/SocialProfileStatus;", "getSocialProfileFollowStatus$annotations", "Companion", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@InterfaceC10096h
public abstract class MediaEntity implements Serializable, ContentTypeAware {
    private static final float DEFAULT_IMAGE_ASPECT_RATIO = 1.0f;
    public static final String KEY_ARTIST_ID = "KEY_ARTIST_ID";
    public static final String KEY_COLLECTION_ID = "KEY_COLLECTION_ID";
    public static final String KEY_CONTAINER_ID = "KEY_CONTAINER_ID";
    public static final String KEY_PERSISTENT_ID = "KEY_PERSISTENT_ID";
    public static final String KEY_RECOMMENDATION_ID = "KEY_RECOMMENDATION_ID";
    public static final float POPULARITY_THRESHOLD = 0.7f;
    private Integer associatedMonth;
    private Attributes attributes;
    private Boolean continuousPlayback;
    private String href;
    private String id;
    private Boolean isFromLibrary;
    private LibraryAttributes libraryAttributes;
    private Meta meta;
    private String next;
    private Map<String, Relationship> relationships;
    private String searchPrefix;
    private final SocialProfileStatus socialProfileFollowStatus;
    private String type;
    private Map<String, Relationship> views;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final InterfaceC8534k<InterfaceC10091c<Object>> $cachedSerializer$delegate = C8535l.m11030a(EnumC8536m.PUBLICATION, new C5803h(2));

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\nR\u0014\u0010\f\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\nR\u0014\u0010\r\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\nR\u0014\u0010\u000e\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\nR\u0014\u0010\u0010\u001a\u00020\u000f8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011¨\u0006\u0013"}, m26487d2 = {"Lcom/apple/android/music/mediaapi/models/MediaEntity$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/MediaEntity;", "serializer", "()Lbk/c;", "", MediaEntity.KEY_ARTIST_ID, "Ljava/lang/String;", MediaEntity.KEY_COLLECTION_ID, MediaEntity.KEY_CONTAINER_ID, MediaEntity.KEY_RECOMMENDATION_ID, MediaEntity.KEY_PERSISTENT_ID, "", "POPULARITY_THRESHOLD", "F", "DEFAULT_IMAGE_ASPECT_RATIO", "SV_MediaApi_release"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        private final /* synthetic */ InterfaceC10091c get$cachedSerializer() {
            return (InterfaceC10091c) MediaEntity.$cachedSerializer$delegate.getValue();
        }

        public final InterfaceC10091c<MediaEntity> serializer() {
            return get$cachedSerializer();
        }

        private Companion() {
        }
    }

    public MediaEntity() {
        this.socialProfileFollowStatus = SocialProfileStatus.PROFILE_NONE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC10091c _init_$_anonymous_() {
        return new C10094f(C19965G.f64588a.mo26494b(MediaEntity.class), new Annotation[0]);
    }

    private final Artwork getArtwork() {
        Attributes attributes;
        Artwork artwork;
        Attributes attributes2 = this.attributes;
        if (attributes2 != null && (artwork = attributes2.getArtwork()) != null) {
            return artwork;
        }
        MediaEntity catalogContent = getCatalogContent();
        if (catalogContent == null || (attributes = catalogContent.attributes) == null) {
            return null;
        }
        return attributes.getArtwork();
    }

    private final MediaEntity getCatalogContent() {
        Map<String, Relationship> map;
        Relationship relationship;
        MediaEntity[] entities;
        Attributes attributes = this.attributes;
        if (!(attributes != null ? C19981l.m26521c(attributes.getHasCatalog(), Boolean.TRUE) : false) || (map = this.relationships) == null || (relationship = map.get(Relationship.CATALOG_RELATIONSHIP_KEY)) == null || (entities = relationship.getEntities()) == null) {
            return null;
        }
        return (MediaEntity) C10075n.m14359S(entities);
    }

    public static /* synthetic */ Artwork getEditorialArtwork$default(MediaEntity mediaEntity, Artwork.EditorialFlavor editorialFlavor, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getEditorialArtwork");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return mediaEntity.getEditorialArtwork(editorialFlavor, z10);
    }

    public static /* synthetic */ String getEditorialArtworkBGColor$default(MediaEntity mediaEntity, Artwork.EditorialFlavor editorialFlavor, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getEditorialArtworkBGColor");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return mediaEntity.getEditorialArtworkBGColor(editorialFlavor, z10);
    }

    public static /* synthetic */ Gradient getEditorialArtworkGradient$default(MediaEntity mediaEntity, Artwork.EditorialFlavor editorialFlavor, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getEditorialArtworkGradient");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return mediaEntity.getEditorialArtworkGradient(editorialFlavor, z10);
    }

    public static /* synthetic */ String getEditorialArtworkImageUrl$default(MediaEntity mediaEntity, Artwork.EditorialFlavor editorialFlavor, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getEditorialArtworkImageUrl");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return mediaEntity.getEditorialArtworkImageUrl(editorialFlavor, z10);
    }

    public static /* synthetic */ String[] getEditorialArtworkTextGradient$default(MediaEntity mediaEntity, Artwork.EditorialFlavor editorialFlavor, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getEditorialArtworkTextGradient");
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return mediaEntity.getEditorialArtworkTextGradient(editorialFlavor, z10);
    }

    public static /* synthetic */ Artwork getUberArtwork$default(MediaEntity mediaEntity, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getUberArtwork");
        }
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        return mediaEntity.getUberArtwork(z10);
    }

    public static /* synthetic */ CollectionItemView toCollectionItemView$default(MediaEntity mediaEntity, Bundle bundle, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toCollectionItemView");
        }
        if ((i10 & 1) != 0) {
            bundle = null;
        }
        return mediaEntity.toCollectionItemView(bundle);
    }

    public static final /* synthetic */ void write$Self(MediaEntity self, InterfaceC18339b output, InterfaceC18177e serialDesc) {
        if (output.mo24452u0(serialDesc) || self.id != null) {
            output.mo3434Z(serialDesc, 0, C18566o0.f59891a, self.id);
        }
        if (output.mo24452u0(serialDesc) || self.type != null) {
            output.mo3434Z(serialDesc, 1, C18566o0.f59891a, self.type);
        }
        if (output.mo24452u0(serialDesc) || self.href != null) {
            output.mo3434Z(serialDesc, 2, C18566o0.f59891a, self.href);
        }
        if (output.mo24452u0(serialDesc) || self.next != null) {
            output.mo3434Z(serialDesc, 3, C18566o0.f59891a, self.next);
        }
        if (output.mo24452u0(serialDesc) || self.attributes != null) {
            output.mo3434Z(serialDesc, 4, Attributes$$serializer.INSTANCE, self.attributes);
        }
        if (output.mo24452u0(serialDesc) || self.relationships != null) {
            output.mo3434Z(serialDesc, 5, RelationshipMapSerializer.INSTANCE, self.relationships);
        }
        if (output.mo24452u0(serialDesc) || self.views != null) {
            output.mo3434Z(serialDesc, 6, RelationshipMapSerializer.INSTANCE, self.views);
        }
        if (output.mo24452u0(serialDesc) || self.meta != null) {
            output.mo3434Z(serialDesc, 7, Meta$$serializer.INSTANCE, self.meta);
        }
        if (output.mo24452u0(serialDesc) || self.libraryAttributes != null) {
            output.mo3434Z(serialDesc, 8, LibraryAttributes$$serializer.INSTANCE, self.libraryAttributes);
        }
        if (output.mo24452u0(serialDesc) || self.continuousPlayback != null) {
            output.mo3434Z(serialDesc, 9, C18551h.f59868a, self.continuousPlayback);
        }
        if (output.mo24452u0(serialDesc) || self.isFromLibrary != null) {
            output.mo3434Z(serialDesc, 10, C18551h.f59868a, self.isFromLibrary);
        }
        if (output.mo24452u0(serialDesc) || self.searchPrefix != null) {
            output.mo3434Z(serialDesc, 11, C18566o0.f59891a, self.searchPrefix);
        }
        if (!output.mo24452u0(serialDesc) && self.associatedMonth == null) {
            return;
        }
        output.mo3434Z(serialDesc, 12, C18521J.f59822a, self.associatedMonth);
    }

    public boolean adjustLibrarySource() {
        return false;
    }

    /* JADX INFO: renamed from: catalogId, reason: from getter */
    public String getId() {
        return this.id;
    }

    public boolean equals(Object other) {
        String str;
        if (this == other) {
            return true;
        }
        if ((other instanceof MediaEntity) && (str = this.id) != null && str.length() != 0) {
            MediaEntity mediaEntity = (MediaEntity) other;
            if (C1732w.m2980y(this.id, mediaEntity.id, false)) {
                LibraryAttributes libraryAttributes = this.libraryAttributes;
                Integer numValueOf = libraryAttributes != null ? Integer.valueOf(libraryAttributes.getLikeState()) : null;
                LibraryAttributes libraryAttributes2 = mediaEntity.libraryAttributes;
                if (C19981l.m26521c(numValueOf, libraryAttributes2 != null ? Integer.valueOf(libraryAttributes2.getLikeState()) : null)) {
                    LibraryAttributes libraryAttributes3 = this.libraryAttributes;
                    Integer numValueOf2 = libraryAttributes3 != null ? Integer.valueOf(libraryAttributes3.getPinAction()) : null;
                    LibraryAttributes libraryAttributes4 = mediaEntity.libraryAttributes;
                    if (C19981l.m26521c(numValueOf2, libraryAttributes4 != null ? Integer.valueOf(libraryAttributes4.getPinAction()) : null)) {
                        LibraryAttributes libraryAttributes5 = this.libraryAttributes;
                        String fetchableArtworkToken = libraryAttributes5 != null ? libraryAttributes5.getFetchableArtworkToken() : null;
                        LibraryAttributes libraryAttributes6 = mediaEntity.libraryAttributes;
                        if (C19981l.m26521c(fetchableArtworkToken, libraryAttributes6 != null ? libraryAttributes6.getFetchableArtworkToken() : null)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final String getAction() {
        Attributes attributes = this.attributes;
        if (attributes != null) {
            return attributes.getAction();
        }
        return null;
    }

    public final Map<ArtworkVariantType, String> getAllArtworkTokens() {
        Map<ArtworkVariantType, String> allArtworkTokens;
        LibraryAttributes libraryAttributes = this.libraryAttributes;
        return (libraryAttributes == null || (allArtworkTokens = libraryAttributes.getAllArtworkTokens()) == null) ? C10086y.f36820a : allArtworkTokens;
    }

    public final String getArtworkBGColor() {
        Artwork artwork = getArtwork();
        if (artwork != null) {
            return artwork.getBgColor();
        }
        return null;
    }

    public final String[] getArtworkJoeColors() {
        Artwork artwork = getArtwork();
        String textColor1 = artwork != null ? artwork.getTextColor1() : null;
        Artwork artwork2 = getArtwork();
        String textColor2 = artwork2 != null ? artwork2.getTextColor2() : null;
        Artwork artwork3 = getArtwork();
        String textColor3 = artwork3 != null ? artwork3.getTextColor3() : null;
        Artwork artwork4 = getArtwork();
        String textColor4 = artwork4 != null ? artwork4.getTextColor4() : null;
        return (textColor1 == null || textColor1.length() == 0 || textColor2 == null || textColor2.length() == 0 || textColor3 == null || textColor3.length() == 0 || textColor4 == null || textColor4.length() == 0) ? new String[0] : new String[]{textColor1, textColor2, textColor3, textColor4};
    }

    public final Integer getAssociatedMonth() {
        return this.associatedMonth;
    }

    public final Attributes getAttributes() {
        return this.attributes;
    }

    public final String getCloudId() {
        LibraryAttributes libraryAttributes = this.libraryAttributes;
        if (libraryAttributes != null) {
            return libraryAttributes.getCloudId();
        }
        return null;
    }

    public Long getCollectionPersistentId() {
        LibraryAttributes libraryAttributes = this.libraryAttributes;
        ItemLibraryAttributes itemLibraryAttributes = libraryAttributes instanceof ItemLibraryAttributes ? (ItemLibraryAttributes) libraryAttributes : null;
        if (itemLibraryAttributes != null) {
            return itemLibraryAttributes.getAlbumPersistentId();
        }
        return null;
    }

    public abstract int getContentType();

    public final Boolean getContinuousPlayback() {
        return this.continuousPlayback;
    }

    public abstract String getDescription();

    public final Artwork getEditorialArtwork(Artwork.EditorialFlavor flavor, boolean fallbackToImage) {
        Map<String, Artwork> editorialArtwork;
        Artwork artwork;
        C19981l.m26525g(flavor, "flavor");
        Attributes attributes = this.attributes;
        if (attributes != null && (editorialArtwork = attributes.getEditorialArtwork()) != null && (artwork = editorialArtwork.get(flavor.getTitle())) != null) {
            return artwork;
        }
        if (fallbackToImage) {
            return getArtwork();
        }
        return null;
    }

    public final String getEditorialArtworkBGColor(Artwork.EditorialFlavor flavor, boolean fallbackToArtworkBGColor) {
        C19981l.m26525g(flavor, "flavor");
        Artwork editorialArtwork = getEditorialArtwork(flavor, fallbackToArtworkBGColor);
        if (editorialArtwork != null) {
            return editorialArtwork.getBgColor();
        }
        return null;
    }

    public final Gradient getEditorialArtworkGradient(Artwork.EditorialFlavor flavor, boolean fallbackToArtworkGradient) {
        C19981l.m26525g(flavor, "flavor");
        Artwork editorialArtwork = getEditorialArtwork(flavor, fallbackToArtworkGradient);
        if (editorialArtwork != null) {
            return editorialArtwork.getGradient();
        }
        return null;
    }

    public final String getEditorialArtworkImageUrl(Artwork.EditorialFlavor flavor, boolean fallbackToImageUrl) {
        C19981l.m26525g(flavor, "flavor");
        Artwork editorialArtwork = getEditorialArtwork(flavor, fallbackToImageUrl);
        if (editorialArtwork != null) {
            return editorialArtwork.getUrl();
        }
        return null;
    }

    public final String[] getEditorialArtworkTextGradient(Artwork.EditorialFlavor flavor, boolean fallbackToArtworkTextGradient) {
        C19981l.m26525g(flavor, "flavor");
        Artwork editorialArtwork = getEditorialArtwork(flavor, fallbackToArtworkTextGradient);
        if (editorialArtwork != null) {
            return editorialArtwork.getTextGradient();
        }
        return null;
    }

    public final EditorialCard getEditorialCard() {
        Attributes attributes = this.attributes;
        Object obj = null;
        if (attributes != null) {
            Meta meta = this.meta;
            if ((meta != null ? meta.getEditorialCard() : null) != null && attributes.getEditorialCard() != null) {
                Meta meta2 = this.meta;
                obj = attributes.getEditorialCard().get(meta2 != null ? meta2.getEditorialCard() : null);
            }
        }
        return (EditorialCard) obj;
    }

    public final MediaEntity[] getEditorialContent() {
        Relationship relationship;
        Map<String, Relationship> map = this.relationships;
        if (map == null || (relationship = map.get("contents")) == null) {
            return null;
        }
        return relationship.getEntities();
    }

    public final String getEditorialContentRecommendationId() {
        Relationship relationship;
        Meta meta;
        Metrics metrics;
        Map<String, Relationship> map = this.relationships;
        if (map == null || (relationship = map.get("contents")) == null || (meta = relationship.getMeta()) == null || (metrics = meta.getMetrics()) == null) {
            return null;
        }
        return metrics.getRecoId();
    }

    public final String getEditorialTitle() {
        Title title;
        Attributes attributes = this.attributes;
        if (attributes == null || (title = attributes.getTitle()) == null) {
            return null;
        }
        return title.getStringForDisplay();
    }

    public final EditorialVideo getEditorialVideo(EditorialVideo.Flavor flavor) {
        Map<String, EditorialVideo> editorialVideo;
        C19981l.m26525g(flavor, "flavor");
        Attributes attributes = this.attributes;
        if (attributes == null || (editorialVideo = attributes.getEditorialVideo()) == null) {
            return null;
        }
        return editorialVideo.get(flavor.getTitle());
    }

    public final Artwork getEditorialVideoPreviewFrameArtwork(EditorialVideo.Flavor flavor) {
        Map<String, EditorialVideo> editorialVideo;
        EditorialVideo editorialVideo2;
        C19981l.m26525g(flavor, "flavor");
        Attributes attributes = this.attributes;
        if (attributes == null || (editorialVideo = attributes.getEditorialVideo()) == null || (editorialVideo2 = editorialVideo.get(flavor.getTitle())) == null) {
            return null;
        }
        return editorialVideo2.getPreviewFrame();
    }

    public final Map<String, Object> getEditorialVideos() {
        Relationship relationship;
        MediaEntity[] entities;
        MediaEntity mediaEntity;
        Attributes attributes;
        Map<String, EditorialVideo> editorialVideo;
        Attributes attributes2 = this.attributes;
        if (attributes2 != null && (editorialVideo = attributes2.getEditorialVideo()) != null) {
            return editorialVideo;
        }
        Map<String, Relationship> map = this.relationships;
        if (map == null || (relationship = map.get(Relationship.ALBUMS_RELATIONSHIP_KEY)) == null || (entities = relationship.getEntities()) == null || (mediaEntity = (MediaEntity) C10075n.m14359S(entities)) == null || (attributes = mediaEntity.attributes) == null) {
            return null;
        }
        return attributes.getEditorialVideo();
    }

    public final String getExplanation() {
        Reason reason;
        Meta meta = this.meta;
        if (meta == null || (reason = meta.getReason()) == null) {
            return null;
        }
        return reason.getStringForDisplay();
    }

    public final String getFetchableArtworkToken() {
        LibraryAttributes libraryAttributes = this.libraryAttributes;
        if (libraryAttributes != null) {
            return libraryAttributes.getFetchableArtworkToken();
        }
        return null;
    }

    public final String getHref() {
        return this.href;
    }

    public final String getId() {
        return this.id;
    }

    public float getImageAspectRatio() {
        InterfaceC23131b mediaApiResourceProvider = MediaApiRepositoryHolder.INSTANCE.getMediaApiResourceProvider();
        return mediaApiResourceProvider != null ? mediaApiResourceProvider.mo27143c() : DEFAULT_IMAGE_ASPECT_RATIO;
    }

    public final String getImageUrl() {
        Artwork artwork = getArtwork();
        if (artwork != null) {
            return artwork.getUrl();
        }
        return null;
    }

    public String getItemUUID() {
        LibraryAttributes libraryAttributes = this.libraryAttributes;
        ItemLibraryAttributes itemLibraryAttributes = libraryAttributes instanceof ItemLibraryAttributes ? (ItemLibraryAttributes) libraryAttributes : null;
        if (itemLibraryAttributes != null) {
            return itemLibraryAttributes.getItemUUID();
        }
        return null;
    }

    public String getKind() {
        PlayParams playParams;
        String kind;
        Attributes attributes = this.attributes;
        return (attributes == null || (playParams = attributes.getPlayParams()) == null || (kind = playParams.getKind()) == null) ? this.type : kind;
    }

    public final LibraryAttributes getLibraryAttributes() {
        return this.libraryAttributes;
    }

    public final Meta getMeta() {
        return this.meta;
    }

    public final String getNext() {
        return this.next;
    }

    public Long getPersistentId() {
        LibraryAttributes libraryAttributes = this.libraryAttributes;
        if (libraryAttributes != null) {
            return Long.valueOf(libraryAttributes.getPersistentId());
        }
        return null;
    }

    public int getPositionInPlaylist() {
        LibraryAttributes libraryAttributes = this.libraryAttributes;
        ItemLibraryAttributes itemLibraryAttributes = libraryAttributes instanceof ItemLibraryAttributes ? (ItemLibraryAttributes) libraryAttributes : null;
        if (itemLibraryAttributes != null) {
            return itemLibraryAttributes.getPositionInPlaylist();
        }
        return -1;
    }

    public String getPositionUUID() {
        LibraryAttributes libraryAttributes = this.libraryAttributes;
        ItemLibraryAttributes itemLibraryAttributes = libraryAttributes instanceof ItemLibraryAttributes ? (ItemLibraryAttributes) libraryAttributes : null;
        if (itemLibraryAttributes != null) {
            return itemLibraryAttributes.getPositionUUID();
        }
        return null;
    }

    public String getRecommendationId() {
        Metrics metrics;
        Meta meta = this.meta;
        if (meta == null || (metrics = meta.getMetrics()) == null) {
            return null;
        }
        return metrics.getRecoId();
    }

    public final Map<String, Relationship> getRelationships() {
        return this.relationships;
    }

    public final String getSearchPrefix() {
        return this.searchPrefix;
    }

    public String getShortName() {
        Attributes attributes = this.attributes;
        if (attributes != null) {
            return attributes.getShortName();
        }
        return null;
    }

    public SocialProfileStatus getSocialProfileFollowStatus() {
        return this.socialProfileFollowStatus;
    }

    public abstract String getSubtitle();

    public String getTitle() {
        Attributes attributes = this.attributes;
        if (attributes != null) {
            return attributes.getName();
        }
        return null;
    }

    public final String getType() {
        return this.type;
    }

    public final Artwork getUberArtwork(boolean fallbackToImage) {
        Artwork uber;
        Attributes attributes = this.attributes;
        if (attributes != null && (uber = attributes.getUber()) != null) {
            return uber;
        }
        if (fallbackToImage) {
            return getArtwork();
        }
        return null;
    }

    public final String getUniversalCloudLibraryId() {
        LibraryAttributes libraryAttributes = this.libraryAttributes;
        if (libraryAttributes != null) {
            return libraryAttributes.getUniversalCloudId();
        }
        return null;
    }

    public String getUrl() {
        Attributes attributes = this.attributes;
        if (attributes != null) {
            return attributes.getUrl();
        }
        return null;
    }

    public final Map<String, Relationship> getViews() {
        return this.views;
    }

    public final boolean hasEditorialArtwork(Artwork.EditorialFlavor flavor) {
        Map<String, Artwork> editorialArtwork;
        C19981l.m26525g(flavor, "flavor");
        Attributes attributes = this.attributes;
        if (attributes == null || (editorialArtwork = attributes.getEditorialArtwork()) == null) {
            return false;
        }
        return editorialArtwork.containsKey(flavor.getTitle());
    }

    public final boolean hasEditorialVideo(EditorialVideo.Flavor flavor) {
        Map<String, EditorialVideo> editorialVideo;
        C19981l.m26525g(flavor, "flavor");
        Attributes attributes = this.attributes;
        if (attributes == null || (editorialVideo = attributes.getEditorialVideo()) == null) {
            return false;
        }
        return editorialVideo.containsKey(flavor.getTitle());
    }

    public final boolean hasGradient() {
        Display display;
        String[] decorations;
        Attributes attributes = this.attributes;
        if (attributes == null || (display = attributes.getDisplay()) == null || (decorations = display.getDecorations()) == null) {
            return false;
        }
        return C10075n.m14354N(decorations, Display.DECORATION_GRADIENT);
    }

    public final boolean hasUber() {
        Attributes attributes = this.attributes;
        return (attributes != null ? attributes.getUber() : null) != null;
    }

    public int hashCode() {
        String str = this.id;
        LibraryAttributes libraryAttributes = this.libraryAttributes;
        Integer numValueOf = libraryAttributes != null ? Integer.valueOf(libraryAttributes.getLikeState()) : null;
        LibraryAttributes libraryAttributes2 = this.libraryAttributes;
        Integer numValueOf2 = libraryAttributes2 != null ? Integer.valueOf(libraryAttributes2.getPinAction()) : null;
        LibraryAttributes libraryAttributes3 = this.libraryAttributes;
        return Objects.hash(str, numValueOf, numValueOf2, libraryAttributes3 != null ? libraryAttributes3.getFetchableArtworkToken() : null);
    }

    public boolean isAvailable() {
        Map<String, Offer> offers;
        LibraryAttributes libraryAttributes = this.libraryAttributes;
        ItemLibraryAttributes itemLibraryAttributes = libraryAttributes instanceof ItemLibraryAttributes ? (ItemLibraryAttributes) libraryAttributes : null;
        Boolean boolValueOf = itemLibraryAttributes != null ? Boolean.valueOf(itemLibraryAttributes.getIsAvailable()) : null;
        Attributes attributes = this.attributes;
        if ((attributes != null ? attributes.getOffers() : null) == null) {
            Attributes attributes2 = this.attributes;
            if ((attributes2 != null ? attributes2.getPlayParams() : null) == null) {
                if (boolValueOf != null) {
                    return boolValueOf.booleanValue();
                }
                return false;
            }
        }
        Attributes attributes3 = this.attributes;
        boolean zContainsKey = (attributes3 == null || (offers = attributes3.getOffers()) == null) ? false : offers.containsKey(OfferKt.SUBSCRIPTION_OFFER);
        Attributes attributes4 = this.attributes;
        boolean z10 = (attributes4 != null ? attributes4.getPlayParams() : null) != null || zContainsKey;
        if (boolValueOf == null) {
            return z10;
        }
        return z10 && boolValueOf.booleanValue();
    }

    public boolean isExplicit() {
        String contentRating;
        Attributes attributes = this.attributes;
        if (attributes == null || (contentRating = attributes.getContentRating()) == null) {
            return false;
        }
        return contentRating.equalsIgnoreCase(ContentRating.EXPLICIT_VALUE);
    }

    public final boolean isFavorite() {
        LibraryAttributes libraryAttributes = this.libraryAttributes;
        return libraryAttributes != null && libraryAttributes.getLikeState() == 2;
    }

    @Override // com.apple.android.music.model.ContentTypeAware
    public boolean isFolder() {
        LibraryAttributes libraryAttributes = this.libraryAttributes;
        PlaylistLibraryAttributes playlistLibraryAttributes = libraryAttributes instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes : null;
        if (playlistLibraryAttributes != null) {
            return playlistLibraryAttributes.getIsFolder();
        }
        return false;
    }

    /* JADX INFO: renamed from: isFromLibrary, reason: from getter */
    public final Boolean getIsFromLibrary() {
        return this.isFromLibrary;
    }

    public final boolean isPopular() {
        Float popularity;
        Attributes attributes = this.attributes;
        if (attributes != null) {
            if (((attributes == null || (popularity = attributes.getPopularity()) == null) ? 0.0f : popularity.floatValue()) >= 0.7f) {
                return true;
            }
        }
        return false;
    }

    public boolean isPublic() {
        LibraryAttributes libraryAttributes = this.libraryAttributes;
        return libraryAttributes != null && libraryAttributes.getIsPublic();
    }

    @Override // com.apple.android.music.model.ContentTypeAware
    public boolean isSmart() {
        LibraryAttributes libraryAttributes = this.libraryAttributes;
        PlaylistLibraryAttributes playlistLibraryAttributes = libraryAttributes instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes : null;
        if (playlistLibraryAttributes != null) {
            return playlistLibraryAttributes.getIsSmart();
        }
        return false;
    }

    @Override // com.apple.android.music.model.ContentTypeAware
    public boolean isSmartGenius() {
        LibraryAttributes libraryAttributes = this.libraryAttributes;
        PlaylistLibraryAttributes playlistLibraryAttributes = libraryAttributes instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes : null;
        if (playlistLibraryAttributes != null) {
            return playlistLibraryAttributes.getIsSmartGenius();
        }
        return false;
    }

    public final boolean isUserCreatedPlaylist() {
        LibraryAttributes libraryAttributes = this.libraryAttributes;
        PlaylistLibraryAttributes playlistLibraryAttributes = libraryAttributes instanceof PlaylistLibraryAttributes ? (PlaylistLibraryAttributes) libraryAttributes : null;
        return playlistLibraryAttributes != null && playlistLibraryAttributes.getCanRemoveItems();
    }

    public boolean isVideo() {
        return false;
    }

    public final long playlistItemPersistentId() {
        Long playlistItemPersistentId;
        LibraryAttributes libraryAttributes = this.libraryAttributes;
        ItemLibraryAttributes itemLibraryAttributes = libraryAttributes instanceof ItemLibraryAttributes ? (ItemLibraryAttributes) libraryAttributes : null;
        if (itemLibraryAttributes == null || (playlistItemPersistentId = itemLibraryAttributes.getPlaylistItemPersistentId()) == null) {
            return 0L;
        }
        return playlistItemPersistentId.longValue();
    }

    public final void setAssociatedMonth(Integer num) {
        this.associatedMonth = num;
    }

    public final void setAttributes(Attributes attributes) {
        this.attributes = attributes;
    }

    public final void setContinuousPlayback(Boolean bool) {
        this.continuousPlayback = bool;
    }

    public final void setFromLibrary(Boolean bool) {
        this.isFromLibrary = bool;
    }

    public final void setHref(String str) {
        this.href = str;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public void setItemUUID(String itemUUID) {
        C19981l.m26525g(itemUUID, "itemUUID");
        if (this.libraryAttributes == null) {
            this.libraryAttributes = new ItemLibraryAttributes(0L);
        }
        LibraryAttributes libraryAttributes = this.libraryAttributes;
        ItemLibraryAttributes itemLibraryAttributes = libraryAttributes instanceof ItemLibraryAttributes ? (ItemLibraryAttributes) libraryAttributes : null;
        if (itemLibraryAttributes != null) {
            itemLibraryAttributes.setItemUUID(itemUUID);
        }
    }

    public final void setLibraryAttributes(LibraryAttributes libraryAttributes) {
        this.libraryAttributes = libraryAttributes;
    }

    public final void setMeta(Meta meta) {
        this.meta = meta;
    }

    public final void setNext(String str) {
        this.next = str;
    }

    public void setPersistentId(long pid) {
        LibraryAttributes libraryAttributes = this.libraryAttributes;
        if (libraryAttributes == null) {
            this.libraryAttributes = new LibraryAttributes(pid);
        } else {
            C19981l.m26522d(libraryAttributes);
            libraryAttributes.setPersistentId(pid);
        }
    }

    public void setPositionUUID(String positionUUID) {
        C19981l.m26525g(positionUUID, "positionUUID");
        if (this.libraryAttributes == null) {
            this.libraryAttributes = new ItemLibraryAttributes(0L);
        }
        LibraryAttributes libraryAttributes = this.libraryAttributes;
        ItemLibraryAttributes itemLibraryAttributes = libraryAttributes instanceof ItemLibraryAttributes ? (ItemLibraryAttributes) libraryAttributes : null;
        if (itemLibraryAttributes != null) {
            itemLibraryAttributes.setPositionUUID(positionUUID);
        }
    }

    public final void setRelationships(Map<String, Relationship> map) {
        this.relationships = map;
    }

    public final void setSearchPrefix(String str) {
        this.searchPrefix = str;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public final void setViews(Map<String, Relationship> map) {
        this.views = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MediaEntity shallowCopy() {
        InterfaceC23815d interfaceC23815dMo26494b = C19965G.f64588a.mo26494b(getClass());
        Iterator it = interfaceC23815dMo26494b.mo26513f().iterator();
        Object obj = null;
        boolean z10 = false;
        Object obj2 = null;
        while (true) {
            if (!it.hasNext()) {
                if (!z10) {
                    break;
                }
                obj = obj2;
                break;
            }
            Object next = it.next();
            List<InterfaceC23822k> parameters = ((InterfaceC23818g) next).getParameters();
            if (!(parameters instanceof Collection) || !parameters.isEmpty()) {
                Iterator<T> it2 = parameters.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (!((InterfaceC23822k) it2.next()).mo30177l()) {
                        }
                    }
                }
            }
            if (z10) {
                break;
            }
            z10 = true;
            obj2 = next;
        }
        InterfaceC23818g interfaceC23818g = (InterfaceC23818g) obj;
        if (interfaceC23818g == null) {
            throw new IllegalArgumentException("Class should have a single no-arg constructor: " + interfaceC23815dMo26494b);
        }
        MediaEntity mediaEntity = (MediaEntity) interfaceC23818g.callBy(C10086y.f36820a);
        mediaEntity.id = this.id;
        mediaEntity.type = this.type;
        mediaEntity.href = this.href;
        mediaEntity.next = this.next;
        mediaEntity.attributes = this.attributes;
        mediaEntity.relationships = this.relationships;
        mediaEntity.views = this.views;
        mediaEntity.meta = this.meta;
        mediaEntity.libraryAttributes = this.libraryAttributes;
        mediaEntity.continuousPlayback = this.continuousPlayback;
        mediaEntity.isFromLibrary = this.isFromLibrary;
        mediaEntity.searchPrefix = this.searchPrefix;
        return mediaEntity;
    }

    public boolean shouldMergeRelationship(String type) {
        C19981l.m26525g(type, "type");
        return true;
    }

    public CollectionItemView toCollectionItemView(Bundle extras) {
        return toCollectionItemView(extras, false);
    }

    public abstract CollectionItemView toCollectionItemView(Bundle extras, boolean shouldMapRelationship);

    public /* synthetic */ MediaEntity(int i10, String str, String str2, String str3, String str4, Attributes attributes, Map map, Map map2, Meta meta, LibraryAttributes libraryAttributes, Boolean bool, Boolean bool2, String str5, Integer num, C18558k0 c18558k0) {
        if ((i10 & 1) == 0) {
            this.id = null;
        } else {
            this.id = str;
        }
        if ((i10 & 2) == 0) {
            this.type = null;
        } else {
            this.type = str2;
        }
        if ((i10 & 4) == 0) {
            this.href = null;
        } else {
            this.href = str3;
        }
        if ((i10 & 8) == 0) {
            this.next = null;
        } else {
            this.next = str4;
        }
        if ((i10 & 16) == 0) {
            this.attributes = null;
        } else {
            this.attributes = attributes;
        }
        if ((i10 & 32) == 0) {
            this.relationships = null;
        } else {
            this.relationships = map;
        }
        if ((i10 & 64) == 0) {
            this.views = null;
        } else {
            this.views = map2;
        }
        if ((i10 & 128) == 0) {
            this.meta = null;
        } else {
            this.meta = meta;
        }
        if ((i10 & 256) == 0) {
            this.libraryAttributes = null;
        } else {
            this.libraryAttributes = libraryAttributes;
        }
        if ((i10 & 512) == 0) {
            this.continuousPlayback = null;
        } else {
            this.continuousPlayback = bool;
        }
        if ((i10 & 1024) == 0) {
            this.isFromLibrary = null;
        } else {
            this.isFromLibrary = bool2;
        }
        if ((i10 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) == 0) {
            this.searchPrefix = null;
        } else {
            this.searchPrefix = str5;
        }
        if ((i10 & 4096) == 0) {
            this.associatedMonth = null;
        } else {
            this.associatedMonth = num;
        }
        this.socialProfileFollowStatus = SocialProfileStatus.PROFILE_NONE;
    }

    public final boolean equals(Map<String, Relationship> map, Map<String, Relationship> map2) {
        if (map == null && map2 == null) {
            return true;
        }
        if (map == null || map2 == null) {
            return false;
        }
        for (String str : map.keySet()) {
            Relationship relationship = map.get(str);
            MediaEntity[] entities = relationship != null ? relationship.getEntities() : null;
            Relationship relationship2 = map2.get(str);
            if (!Arrays.equals(entities, relationship2 != null ? relationship2.getEntities() : null)) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ void getAttributes$annotations() {
    }

    public static /* synthetic */ void getContinuousPlayback$annotations() {
    }

    public static /* synthetic */ void getHref$annotations() {
    }

    public static /* synthetic */ void getId$annotations() {
    }

    public static /* synthetic */ void getLibraryAttributes$annotations() {
    }

    public static /* synthetic */ void getMeta$annotations() {
    }

    public static /* synthetic */ void getNext$annotations() {
    }

    @InterfaceC10096h(with = RelationshipMapSerializer.class)
    public static /* synthetic */ void getRelationships$annotations() {
    }

    public static /* synthetic */ void getSocialProfileFollowStatus$annotations() {
    }

    public static /* synthetic */ void getType$annotations() {
    }

    @InterfaceC10096h(with = RelationshipMapSerializer.class)
    public static /* synthetic */ void getViews$annotations() {
    }
}
